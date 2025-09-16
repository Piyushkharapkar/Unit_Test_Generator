import axios from 'axios';

const api = axios.create({
    baseURL: 'http://localhost:8083', // This should match your backend port
    withCredentials: true, // This is crucial for sending the session cookie
});

export default api;