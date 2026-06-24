import { useState } from 'react'
import { apiRequest } from './api'
import AuthPanel from './components/AuthPanel'
import AppointmentPanel from './components/AppointmentPanel'
import AppointmentList from './components/AppointmentList'
import './App.css'

function App() {
  const [accountForm, setAccountForm] = useState({
    fullName: '',
    email: '',
    password: '',
  })
  const [token, setToken] = useState('')
  const [accountStatus, setAccountStatus] = useState('')

  const [appointmentForm, setAppointmentForm] = useState({
    doctorId: '1',
    appointmentDate: '',
    slotStart: '10:00:00',
    slotEnd: '10:30:00',
  })
  const [appointmentStatus, setAppointmentStatus] = useState('')
  const [slots, setSlots] = useState([])
  const [appointments, setAppointments] = useState([])

  function handleAccountChange(event) {
    const { name, value } = event.target

    setAccountForm((currentForm) => ({
      ...currentForm,
      [name]: value,
    }))
  }

  function handleAppointmentChange(event) {
    const { name, value } = event.target

    setAppointmentForm((currentForm) => ({
      ...currentForm,
      [name]: value,
    }))
  }

  function getAuthHeaders() {
    return {
      Authorization: `Bearer ${token}`,
    }
  }

  async function handleRegister() {
    try {
      setAccountStatus('Registering user...')

      await apiRequest('/auth/register', {
        method: 'POST',
        body: JSON.stringify(accountForm),
      })

      setAccountStatus('User registered successfully')
    } catch (error) {
      setAccountStatus(error.message)
    }
  }

  async function handleLogin() {
    try {
      setAccountStatus('Logging in...')

      const data = await apiRequest('/auth/login', {
        method: 'POST',
        body: JSON.stringify({
          email: accountForm.email,
          password: accountForm.password,
        }),
      })

      setToken(data.token)
      setAccountStatus('Login successful')
    } catch (error) {
      setAccountStatus(error.message)
    }
  }

  async function handleFetchSlots() {
    try {
      setAppointmentStatus('Fetching available slots...')

      const data = await apiRequest(
        `/appointments/slots?doctorId=${appointmentForm.doctorId}&date=${appointmentForm.appointmentDate}`,
        {
          method: 'GET',
          headers: getAuthHeaders(),
        }
      )

      setSlots(data)
      setAppointmentStatus('Available slots loaded')
    } catch (error) {
      setAppointmentStatus(error.message)
    }
  }

  async function handleBookAppointment() {
    try {
      setAppointmentStatus('Booking appointment...')

      await apiRequest('/appointments', {
        method: 'POST',
        headers: getAuthHeaders(),
        body: JSON.stringify({
          doctorId: Number(appointmentForm.doctorId),
          appointmentDate: appointmentForm.appointmentDate,
          slotStart: appointmentForm.slotStart,
          slotEnd: appointmentForm.slotEnd,
        }),
      })

      setAppointmentStatus('Appointment booked successfully. Processing notification event...')
      await handleFetchAppointments()
    } catch (error) {
      setAppointmentStatus(error.message)
    }
  }

  async function handleFetchAppointments() {
    try {
      const data = await apiRequest('/appointments/my', {
        method: 'GET',
        headers: getAuthHeaders(),
      })

      setAppointments(data)
    } catch (error) {
      setAppointmentStatus(error.message)
    }
  }

  async function handleCancelAppointment(appointmentId) {
    try {
      setAppointmentStatus('Cancelling appointment...')

      await apiRequest(`/appointments/${appointmentId}`, {
        method: 'DELETE',
        headers: getAuthHeaders(),
      })

      setAppointmentStatus('Appointment cancelled successfully')
      await handleFetchAppointments()
    } catch (error) {
      setAppointmentStatus(error.message)
    }
  }

  return (
    <main className="app">
      <div className="container">
        <header className="header">
          <h1>Healthcare Appointment Platform</h1>
          <p>Register, login, book appointments, and watch event processing status.</p>
        </header>

        <div className="grid">
          <AuthPanel
            accountForm={accountForm}
            accountStatus={accountStatus}
            token={token}
            onAccountChange={handleAccountChange}
            onRegister={handleRegister}
            onLogin={handleLogin}
          />

          <AppointmentPanel
            appointmentForm={appointmentForm}
            appointmentStatus={appointmentStatus}
            slots={slots}
            token={token}
            onAppointmentChange={handleAppointmentChange}
            onFetchSlots={handleFetchSlots}
            onBookAppointment={handleBookAppointment}
          />

          <AppointmentList
            appointments={appointments}
            token={token}
            onFetchAppointments={handleFetchAppointments}
            onCancelAppointment={handleCancelAppointment}
          />
        </div>
      </div>
    </main>
  )
}

export default App