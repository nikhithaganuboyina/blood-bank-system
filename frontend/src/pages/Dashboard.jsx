import React from 'react';

const Dashboard = () => {
  return (
    <div className="page-container container">
      <div className="glass-card animate-fade-in">
        <h1 className="gradient-text" style={{ fontSize: '2.5rem', marginBottom: '1rem' }}>Admin Dashboard</h1>
        <p style={{ color: 'var(--text-secondary)', marginBottom: '2rem' }}>
          Welcome to the Blood Bank Management System. Select an option from the navigation to get started.
        </p>

        <div className="grid-cards">
          <div className="glass-panel" style={{ padding: '1.5rem' }}>
            <h3 style={{ marginBottom: '0.5rem', color: 'var(--accent-primary)' }}>Blood Inventory</h3>
            <p style={{ color: 'var(--text-secondary)', fontSize: '0.875rem' }}>View and manage current blood stock levels across all groups.</p>
          </div>
          
          <div className="glass-panel" style={{ padding: '1.5rem' }}>
            <h3 style={{ marginBottom: '0.5rem', color: 'var(--info)' }}>Donors</h3>
            <p style={{ color: 'var(--text-secondary)', fontSize: '0.875rem' }}>Register new donors and view donation history.</p>
          </div>

          <div className="glass-panel" style={{ padding: '1.5rem' }}>
            <h3 style={{ marginBottom: '0.5rem', color: 'var(--warning)' }}>Hospitals</h3>
            <p style={{ color: 'var(--text-secondary)', fontSize: '0.875rem' }}>Manage hospital blood requests and dispatch records.</p>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
