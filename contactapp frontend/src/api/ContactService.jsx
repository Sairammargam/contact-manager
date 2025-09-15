import authService from './AuthService';

const API_URL = 'http://localhost:8080/contacts';

// Helper function to get authenticated axios instance
const getAuthAxios = () => {
    const token = authService.getToken();
    return authService.getAuthAxios();
};

export async function saveContact(contact) {
    return await getAuthAxios().post(API_URL, contact);
}

export async function getContacts(page = 0, size = 10) {
    return await getAuthAxios().get(`${API_URL}?page=${page}&size=${size}`);
}

export async function getContact(id) {
    return await getAuthAxios().get(`${API_URL}/${id}`);
}

export async function updateContact(id, contact) {
    return await getAuthAxios().put(`${API_URL}/${id}`, contact);
}

export async function updatePhoto(formData) {
    return await getAuthAxios().put(`${API_URL}/photo`, formData);
}

export async function deleteContact(id) {
    return await getAuthAxios().delete(`${API_URL}/${id}`);
}

