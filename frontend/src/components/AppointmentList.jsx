function AppointmentList({
  appointments,
  token,
  onFetchAppointments,
  onCancelAppointment,
}) {
  return (
    <section className="panel">
      <div className="panel-header">
        <h2>My Appointments</h2>

        <button type="button" onClick={onFetchAppointments} disabled={!token}>
          Refresh
        </button>
      </div>

      {!token && (
        <p className="status">Login first to view your appointments.</p>
      )}

      {token && appointments.length === 0 && (
        <p className="status">No appointments loaded yet.</p>
      )}

      {appointments.length > 0 && (
        <div className="appointment-list">
          {appointments.map((appointment) => (
            <article className="appointment-card" key={appointment.id}>
              <div>
                <strong>
                  Doctor #{appointment.doctorId}
                </strong>
                <p>
                  {appointment.appointmentDate} | {appointment.slotStart} - {appointment.slotEnd}
                </p>
              </div>

              <div className="badges">
                <span className="badge">{appointment.status}</span>
                <span className="badge processing">
                  {appointment.processingStatus}
                </span>
              </div>

              <button
                type="button"
                className="danger"
                disabled={appointment.status === 'CANCELLED'}
                onClick={() => onCancelAppointment(appointment.id)}
                >
                Cancel
                </button>
            </article>
          ))}
        </div>
      )}
    </section>
  )
}

export default AppointmentList