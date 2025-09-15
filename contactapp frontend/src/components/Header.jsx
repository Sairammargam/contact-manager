import React from 'react'

const Header = ({toggleModal, nbOfContacts, isAdmin=false, isAuthenticated=false, onLogout}) => {
  return (
    
    <header className="header">
        <div className="container">
            <h3 style={{display:'flex', alignItems:'center', gap:'8px'}}>
              <i className="bi bi-journal-text"></i>
              Contact Manager <span style={{fontWeight:400, color:'#6c757d'}}>({nbOfContacts || 0})</span>
            </h3>
            <div style={{display:'flex', gap:'8px'}}>
            {isAdmin && (
            <button onClick={()=> toggleModal(true)} className="btn">
                <i className="bi bi-plus-quare"></i>
                Add New Contact     
            </button>
            )}
            {!isAuthenticated ? (
              <a className="btn" href="/login">Login</a>
            ) : (
              <button onClick={onLogout} className="btn btn-danger">Logout</button>
            )}
            </div>
        </div>
    </header>
  )
}

export default Header