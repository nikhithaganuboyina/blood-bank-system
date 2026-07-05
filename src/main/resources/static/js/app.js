const API_URL = '/api'; // Using relative path because it's served by Spring Boot!

// Global state
const App = {
    token: localStorage.getItem('token'),
    user: JSON.parse(localStorage.getItem('user') || 'null'),

    // Utility: Show alerts
    showAlert(elementId, message, isError = true) {
        const alertEl = document.getElementById(elementId);
        if (!alertEl) return;
        alertEl.textContent = message;
        alertEl.className = `alert ${isError ? 'error' : 'success'}`;
        alertEl.style.display = 'block';
        setTimeout(() => { alertEl.style.display = 'none'; }, 5000);
    },

    // Utility: Fetch Wrapper with JWT
    async fetchAPI(endpoint, options = {}) {
        const headers = {
            'Content-Type': 'application/json',
            ...(options.headers || {})
        };

        if (this.token) {
            headers['Authorization'] = `Bearer ${this.token}`;
        }

        try {
            const response = await fetch(`${API_URL}${endpoint}`, {
                ...options,
                headers
            });
            
            const contentType = response.headers.get("content-type");
            let data;
            if (contentType && contentType.indexOf("application/json") !== -1) {
                data = await response.json();
            } else {
                data = await response.text();
            }

            if (!response.ok) {
                throw new Error(typeof data === 'string' ? data : (data.message || 'Something went wrong'));
            }
            return data;
        } catch (error) {
            throw error;
        }
    },

    // Authentication: Login
    async login(email, password) {
        try {
            const data = await this.fetchAPI('/auth/login', {
                method: 'POST',
                body: JSON.stringify({ email, password })
            });
            
            this.token = data.token;
            this.user = data;
            localStorage.setItem('token', data.token);
            localStorage.setItem('user', JSON.stringify(data));
            
            const roles = data.roles || [];
            let primaryRole = 'ROLE_USER';
            if (roles.includes('ROLE_ADMIN')) primaryRole = 'ROLE_ADMIN';
            else if (roles.includes('ROLE_HOSPITAL')) primaryRole = 'ROLE_HOSPITAL';
            else if (roles.includes('ROLE_DONOR')) primaryRole = 'ROLE_DONOR';

            window.location.href = '/login-success.html?role=' + primaryRole;
        } catch (error) {
            this.showAlert('login-alert', error.message);
        }
    },

    // Authentication: Register
    async register(userData) {
        try {
            await this.fetchAPI('/auth/register', {
                method: 'POST',
                body: JSON.stringify(userData)
            });
            
            window.location.href = '/register-success.html';
        } catch (error) {
            this.showAlert('register-alert', error.message);
        }
    },

    // Authentication: Logout
    logout() {
        this.token = null;
        this.user = null;
        localStorage.removeItem('token');
        localStorage.removeItem('user');
        window.location.href = '/index.html';
    },

    // Donations: Schedule Donation
    async scheduleDonation(donationData) {
        try {
            if (!this.user || !this.user.id) throw new Error("Not logged in");
            donationData.userId = this.user.id;
            
            const data = await this.fetchAPI('/donations/schedule', {
                method: 'POST',
                body: JSON.stringify(donationData)
            });
            
            this.showAlert('schedule-alert', 'Donation successfully scheduled!', false);
            setTimeout(() => {
                window.location.href = '/donor-dashboard.html';
            }, 2000);
        } catch (error) {
            this.showAlert('schedule-alert', error.message);
        }
    },

    // --- BLOOD INVENTORY API ---
    async getInventory() {
        return await this.fetchAPI('/inventory');
    },

    async updateInventory(bloodGroup, units, isAdding) {
        return await this.fetchAPI(`/inventory/update?bloodGroup=${encodeURIComponent(bloodGroup)}&units=${units}&isAdding=${isAdding}`, {
            method: 'PUT'
        });
    },

    // --- BLOOD REQUESTS API ---
    async createBloodRequest(requestData) {
        return await this.fetchAPI('/requests', {
            method: 'POST',
            body: JSON.stringify(requestData)
        });
    },

    async getAllBloodRequests() {
        return await this.fetchAPI('/requests');
    },

    async getHospitalRequests(hospitalId) {
        return await this.fetchAPI(`/requests/hospital/${hospitalId}`);
    },

    async updateRequestStatus(requestId, status) {
        return await this.fetchAPI(`/requests/${requestId}/status?status=${encodeURIComponent(status)}`, {
            method: 'PUT'
        });
    },

    // --- DONOR PROFILE API ---
    async getDonorProfile(userId) {
        return await this.fetchAPI(`/donors/user/${userId}`);
    },

    // Dashboard Initialization
    initDashboard() {
        if (!this.token) {
            window.location.href = '/login.html';
            return;
        }

        const userNameEl = document.getElementById('user-name');
        if (userNameEl && this.user) {
            userNameEl.textContent = this.user.name || 'User';
        }
        
        // Setup logout button
        const logoutBtn = document.getElementById('logout-btn');
        if (logoutBtn) {
            logoutBtn.addEventListener('click', (e) => {
                e.preventDefault();
                this.logout();
            });
        }
        
        // Fetch real-time statistics
        this.fetchStats();
    },

    // Fetch live statistics from database
    async fetchStats() {
        try {
            const data = await this.fetchAPI('/stats');
            
            // Update Landing Page Counters (if they exist)
            const livesSavedEl = document.getElementById('live-saved-count');
            const totalDonorsEl = document.getElementById('live-donors-count');
            const totalHospitalsEl = document.getElementById('live-hospitals-count');
            
            if (livesSavedEl) livesSavedEl.setAttribute('data-target', data.livesSaved || 0);
            if (totalDonorsEl) totalDonorsEl.setAttribute('data-target', data.totalDonors || 0);
            if (totalHospitalsEl) totalHospitalsEl.setAttribute('data-target', data.totalHospitals || 0);
            
            // Update Dashboard Static Numbers (if they exist)
            const dashDonorsEl = document.getElementById('dash-donors');
            const dashDonationsEl = document.getElementById('dash-donations');
            const dashHospitalsEl = document.getElementById('dash-hospitals');
            
            if (dashDonorsEl) dashDonorsEl.innerText = data.totalDonors || 0;
            if (dashDonationsEl) dashDonationsEl.innerText = data.totalDonations || 0;
            if (dashHospitalsEl) dashHospitalsEl.innerText = data.totalHospitals || 0;

        } catch (error) {
            console.error("Failed to load live stats:", error);
        }
    }
};
