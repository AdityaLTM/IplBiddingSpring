export type UserRole = 'ADMIN' | 'ORGANIZER'

export interface User {
    id?: number
    username?: string
    password?: string
    role?: UserRole
}
