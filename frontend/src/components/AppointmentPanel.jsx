function AppointmentPanel({
  appointmentForm,
  appointmentStatus,
  slots,
  token,
  onAppointmentChange,
  onFetchSlots,
  onBookAppointment,
}) {
  return (
    <section className="panel">
      <h2>Book Appointment</h2>

      {!token && (
        <p className="status">Login first to book and view appointments.</p>
      )}

      <form className="form">
        <label>
          Doctor ID
          <input
            name="doctorId"
            type="number"
            value={appointmentForm.doctorId}
            onChange={onAppointmentChange}
          />
        </label>

        <label>
          Date
          <input
            name="appointmentDate"
            type="date"
            value={appointmentForm.appointmentDate}
            onChange={onAppointmentChange}
          />
        </label>

        <label>
          Slot Start
            <input
            name="slotStart"
            type="time"
            value={appointmentForm.slotStart}
            readOnly
            />
        </label>

        <label>
          Slot End
            <input
            name="slotEnd"
            type="time"
            value={appointmentForm.slotEnd}
            readOnly
            />
        </label>

        <div className="actions">
          <button type="button" onClick={onFetchSlots} disabled={!token}>
            Fetch Slots
          </button>

          <button
            type="button"
            className="secondary"
            onClick={onBookAppointment}
            disabled={!token}
          >
            Book Appointment
          </button>
        </div>

        {appointmentStatus && <p className="status">{appointmentStatus}</p>}
      </form>

      {slots.length > 0 && (
        <div className="slots">
          <h3>Available Slots</h3>

          <div className="slot-list">
            {slots.map((slot) => (
              <button
                key={`${slot.slotStart}-${slot.slotEnd}`}
                type="button"
                className={slot.available ? 'slot' : 'slot unavailable'}
                disabled={!slot.available}
                onClick={() => {
                  onAppointmentChange({
                    target: {
                      name: 'slotStart',
                      value: slot.slotStart,
                    },
                  })

                  onAppointmentChange({
                    target: {
                      name: 'slotEnd',
                      value: slot.slotEnd,
                    },
                  })
                }}
              >
                {slot.slotStart} - {slot.slotEnd}
              </button>
            ))}
          </div>
        </div>
      )}
    </section>
  )
}

export default AppointmentPanel