import json
import time

import pika
import requests

RABBITMQ_HOST = "localhost"
QUEUE_NAME = "appointment.created.queue"
SPRING_API_BASE_URL = "http://localhost:8080"


def update_processing_status(appointment_id, processing_status):
    url = f"{SPRING_API_BASE_URL}/api/appointments/{appointment_id}/processing-status"

    payload = {
        "processingStatus": processing_status
    }

    response = requests.patch(url, json=payload, timeout=10)

    if response.status_code >= 400:
        print(f"Failed to update processing status: {response.status_code} {response.text}")
    else:
        print(f"Processing status updated to {processing_status}")


def process_appointment_event(event):
    appointment_id = event["appointmentId"]
    patient_name = event["patientName"]
    patient_email = event["patientEmail"]
    appointment_date = event["appointmentDate"]
    slot_start = event["slotStart"]

    print("Received appointment event")
    print(f"Appointment ID: {appointment_id}")
    print(f"Patient: {patient_name} <{patient_email}>")
    print(f"Appointment: {appointment_date} at {slot_start}")

    update_processing_status(appointment_id, "NOTIFICATION_PROCESSING")

    print("Sending notification...")
    time.sleep(2)

    print(f"Notification sent to {patient_email}")
    update_processing_status(appointment_id, "NOTIFICATION_SENT")


def on_message(channel, method, properties, body):
    try:
        event = json.loads(body)
        process_appointment_event(event)

        channel.basic_ack(delivery_tag=method.delivery_tag)
    except Exception as error:
        print(f"Error processing message: {error}")
        channel.basic_nack(delivery_tag=method.delivery_tag, requeue=False)


def main():
    connection = pika.BlockingConnection(
        pika.ConnectionParameters(host=RABBITMQ_HOST)
    )

    channel = connection.channel()

    channel.queue_declare(queue=QUEUE_NAME, durable=True)
    channel.basic_qos(prefetch_count=1)

    channel.basic_consume(
        queue=QUEUE_NAME,
        on_message_callback=on_message
    )

    print("Python worker started")
    print(f"Waiting for messages from queue: {QUEUE_NAME}")

    channel.start_consuming()


if __name__ == "__main__":
    main()