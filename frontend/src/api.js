const API_BASE_URL = 'http://localhost:8080/api'

export async function apiRequest(path, options = {}) {
    const response = await fetch(`${API_BASE_URL}${path}`, {
    ...options,
    headers: {
        'Content-Type': 'application/json',
        ...options.headers,
    },
    })

  const data = await response.json().catch(() => null)

if (!response.ok) {
  let errorMessage = 'Something went wrong'

  if (data?.errors) {
    if (Array.isArray(data.errors)) {
      errorMessage = data.errors.join(', ')
    } else if (typeof data.errors === 'object') {
      errorMessage = Object.values(data.errors).join(', ')
    }
  } else if (data?.message) {
    errorMessage = data.message
  } else if (data?.error) {
    errorMessage = data.error
  }

  throw new Error(errorMessage)
}

  return data
}