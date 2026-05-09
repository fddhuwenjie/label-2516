const API_BASE = 'http://localhost:8516/api';
const UPLOAD_BASE = 'http://localhost:8516';

// 处理图片路径，上传的图片需要加上后端地址
function getImageUrl(path) {
    if (!path) return null;
    if (path.startsWith('/uploads/')) {
        return UPLOAD_BASE + path;
    }
    return path;
}

const api = {
    async request(method, url, data) {
        const options = {
            method,
            headers: { 'Content-Type': 'application/json' },
            credentials: 'include' // 支持Session跨域携带Cookie
        };
        if (data) options.body = JSON.stringify(data);
        const response = await fetch(API_BASE + url, options);
        return response.json();
    },
    get(url) { return this.request('GET', url); },
    post(url, data) { return this.request('POST', url, data); },
    put(url, data) { return this.request('PUT', url, data); },
    delete(url) { return this.request('DELETE', url); },
    
    async upload(file) {
        const formData = new FormData();
        formData.append('file', file);
        const response = await fetch(API_BASE + '/pet/upload', {
            method: 'POST',
            body: formData,
            credentials: 'include'
        });
        return response.json();
    }
};
