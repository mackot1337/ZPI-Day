export function authHeader(login, password) {
  return 'Basic ' + btoa(login + ':' + password)
}
