import React, { useState, useEffect } from 'react';
import api from '../services/api';
import { Search, Heart, MapPin } from 'lucide-react';

const Donor = () => {
  const [donors, setDonors] = useState([]);
  const [searchGroup, setSearchGroup] = useState('O+');
  const [searchCity, setSearchCity] = useState('');
  const [loading, setLoading] = useState(false);

  const fetchDonors = async () => {
    setLoading(true);
    try {
      const response = await api.get(`/donors/search?bloodGroup=${encodeURIComponent(searchGroup)}${searchCity ? `&city=${encodeURIComponent(searchCity)}` : ''}`);
      setDonors(response.data);
    } catch (error) {
      console.error("Error fetching donors", error);
    }
    setLoading(false);
  };

  useEffect(() => {
    fetchDonors();
  }, []);

  return (
    <div className="page-container container">
      <div className="glass-card animate-fade-in" style={{ marginBottom: '2rem' }}>
        <h2 style={{ fontSize: '2rem', marginBottom: '1.5rem', color: 'var(--accent-primary)' }}>Find Donors</h2>
        
        <div style={{ display: 'flex', gap: '1rem', flexWrap: 'wrap', alignItems: 'flex-end' }}>
          <div style={{ flex: '1 1 200px' }}>
            <label className="form-label">Blood Group</label>
            <select className="form-input" value={searchGroup} onChange={(e) => setSearchGroup(e.target.value)}>
              {['A+', 'A-', 'B+', 'B-', 'AB+', 'AB-', 'O+', 'O-'].map(bg => (
                <option key={bg} value={bg}>{bg}</option>
              ))}
            </select>
          </div>
          
          <div style={{ flex: '2 1 300px' }}>
            <label className="form-label">City (Optional)</label>
            <input 
              type="text" 
              className="form-input" 
              placeholder="e.g. New York" 
              value={searchCity}
              onChange={(e) => setSearchCity(e.target.value)}
            />
          </div>

          <button onClick={fetchDonors} className="btn btn-primary" style={{ padding: '0.75rem 2rem' }}>
            <Search size={18} /> Search
          </button>
        </div>
      </div>

      <div className="grid-cards">
        {loading ? (
          <p style={{ color: 'var(--text-secondary)' }}>Searching...</p>
        ) : donors.length === 0 ? (
          <p style={{ color: 'var(--text-secondary)' }}>No donors found matching your criteria.</p>
        ) : (
          donors.map((donor) => (
            <div key={donor.id} className="glass-panel" style={{ padding: '1.5rem', position: 'relative' }}>
              <div style={{ 
                position: 'absolute', top: '-1rem', right: '1rem', 
                background: 'var(--accent-primary)', color: 'white',
                padding: '0.5rem', borderRadius: 'var(--radius-md)', fontWeight: 'bold'
              }}>
                {donor.bloodGroup}
              </div>
              <h3 style={{ marginBottom: '0.5rem', display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Heart size={18} color="var(--accent-primary)" /> {donor.user.name}
              </h3>
              <p style={{ color: 'var(--text-secondary)', display: 'flex', alignItems: 'center', gap: '0.5rem', marginBottom: '0.5rem' }}>
                <MapPin size={16} /> {donor.city}
              </p>
              <p style={{ color: 'var(--text-secondary)' }}>{donor.contactNumber}</p>
            </div>
          ))
        )}
      </div>
    </div>
  );
};

export default Donor;
