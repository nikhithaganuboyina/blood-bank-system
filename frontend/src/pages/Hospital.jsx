import React, { useState, useEffect } from 'react';
import api from '../services/api';
import { Hospital as HospitalIcon, Activity } from 'lucide-react';

const Hospital = () => {
  const [hospitals, setHospitals] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchHospitals = async () => {
      try {
        const response = await api.get('/hospitals');
        setHospitals(response.data);
      } catch (error) {
        console.error("Error fetching hospitals", error);
      }
      setLoading(false);
    };

    fetchHospitals();
  }, []);

  return (
    <div className="page-container container">
      <div className="glass-card animate-fade-in" style={{ marginBottom: '2rem' }}>
        <h2 style={{ fontSize: '2rem', marginBottom: '0.5rem', color: 'var(--info)' }}>Partner Hospitals</h2>
        <p style={{ color: 'var(--text-secondary)' }}>View registered hospitals and their contact information.</p>
      </div>

      <div className="grid-cards">
        {loading ? (
          <p style={{ color: 'var(--text-secondary)' }}>Loading hospitals...</p>
        ) : hospitals.length === 0 ? (
          <p style={{ color: 'var(--text-secondary)' }}>No hospitals registered yet.</p>
        ) : (
          hospitals.map((hospital) => (
            <div key={hospital.id} className="glass-panel animate-fade-in" style={{ padding: '1.5rem' }}>
              <div style={{ display: 'flex', alignItems: 'center', gap: '1rem', marginBottom: '1rem' }}>
                <div style={{ 
                  background: 'rgba(76, 201, 240, 0.15)', padding: '0.75rem', 
                  borderRadius: 'var(--radius-md)', color: 'var(--info)' 
                }}>
                  <HospitalIcon size={24} />
                </div>
                <div>
                  <h3 style={{ fontSize: '1.25rem' }}>{hospital.hospitalName}</h3>
                  <p style={{ color: 'var(--text-secondary)', fontSize: '0.875rem' }}>{hospital.city}</p>
                </div>
              </div>
              
              <div style={{ borderTop: '1px solid var(--border-color)', paddingTop: '1rem', fontSize: '0.875rem' }}>
                <p style={{ marginBottom: '0.25rem' }}><strong style={{ color: 'var(--text-primary)' }}>Contact:</strong> {hospital.contactPerson}</p>
                <p style={{ marginBottom: '0.25rem' }}><strong style={{ color: 'var(--text-primary)' }}>Phone:</strong> {hospital.contactNumber}</p>
                <p><strong style={{ color: 'var(--text-primary)' }}>Address:</strong> {hospital.address}</p>
              </div>
            </div>
          ))
        )}
      </div>
    </div>
  );
};

export default Hospital;
