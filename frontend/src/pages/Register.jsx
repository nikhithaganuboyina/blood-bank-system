import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { Droplet, ArrowRight, UserPlus } from 'lucide-react';
import AuthService from '../services/auth.service';

const Register = () => {
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState('');
  const [successful, setSuccessful] = useState(false);
  const navigate = useNavigate();

  const handleRegister = async (e) => {
    e.preventDefault();
    setMessage('');
    setSuccessful(false);
    setLoading(true);

    try {
      await AuthService.register(name, email, password);
      setMessage('Registration successful! Please login.');
      setSuccessful(true);
      setLoading(false);
      setTimeout(() => navigate('/login'), 2000);
    } catch (error) {
      const resMessage =
        (error.response && error.response.data) ||
        error.message ||
        error.toString();
      setMessage(resMessage);
      setSuccessful(false);
      setLoading(false);
    }
  };

  return (
    <div className="flex-center" style={{ minHeight: '100vh', padding: '2rem' }}>
      <div className="glass-card animate-fade-in" style={{ width: '100%', maxWidth: '450px', padding: '2.5rem' }}>
        
        <div style={{ textAlign: 'center', marginBottom: '2rem' }}>
          <div className="flex-center" style={{ 
            width: '64px', height: '64px', borderRadius: '50%', 
            background: 'var(--bg-glass)', color: 'var(--text-primary)',
            margin: '0 auto 1rem auto', border: '1px solid var(--border-color)'
          }}>
            <UserPlus size={28} />
          </div>
          <h2 style={{ fontSize: '1.75rem', marginBottom: '0.5rem' }}>Join the Cause</h2>
          <p style={{ color: 'var(--text-secondary)' }}>Register as a donor or hospital</p>
        </div>

        <form onSubmit={handleRegister}>
          <div className="form-group">
            <label className="form-label" htmlFor="name">Full Name</label>
            <input
              type="text"
              id="name"
              className="form-input"
              placeholder="John Doe"
              value={name}
              onChange={(e) => setName(e.target.value)}
              required
            />
          </div>

          <div className="form-group">
            <label className="form-label" htmlFor="email">Email Address</label>
            <input
              type="email"
              id="email"
              className="form-input"
              placeholder="john@example.com"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              required
            />
          </div>

          <div className="form-group">
            <label className="form-label" htmlFor="password">Password</label>
            <input
              type="password"
              id="password"
              className="form-input"
              placeholder="At least 6 characters"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              required
              minLength="6"
            />
          </div>

          {message && (
            <div style={{
              padding: '0.75rem', borderRadius: '8px', marginBottom: '1rem',
              background: successful ? 'rgba(43, 147, 72, 0.1)' : 'rgba(230, 57, 70, 0.1)', 
              border: `1px solid ${successful ? 'var(--success)' : 'var(--accent-primary)'}`,
              color: successful ? '#52b788' : '#ff6b6b', 
              fontSize: '0.875rem', textAlign: 'center'
            }}>
              {message}
            </div>
          )}

          <button 
            type="submit" 
            className="btn btn-primary" 
            style={{ width: '100%', marginTop: '1rem' }}
            disabled={loading}
          >
            {loading ? 'Processing...' : 'Create Account'}
            {!loading && <ArrowRight size={20} />}
          </button>
        </form>

        <div style={{ textAlign: 'center', marginTop: '2rem', fontSize: '0.875rem', color: 'var(--text-secondary)' }}>
          Already have an account? <Link to="/login" style={{ color: 'var(--text-primary)', textDecoration: 'underline', fontWeight: '500' }}>Sign In</Link>
        </div>

      </div>
    </div>
  );
};

export default Register;
