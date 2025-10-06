// src/pages/ContactPage.js
import React from 'react';

const ContactPage = () => {
  return (
    <div className="container py-5" id="contact">
      <h2 className="text-center text-primary mb-4">Contact Me</h2>
      <form className="mx-auto" style={{maxWidth:"500px"}}>
        <div className="mb-3">
          <label className="form-label">Name</label>
          <input type="text" className="form-control" placeholder="Your Name" />
        </div>
        <div className="mb-3">
          <label className="form-label">Email</label>
          <input type="email" className="form-control" placeholder="you@example.com" />
        </div>
        <div className="mb-3">
          <label className="form-label">Message</label>
          <textarea className="form-control" rows="4" placeholder="Your message"></textarea>
        </div>
        <button type="submit" className="btn btn-primary w-100">Send Message</button>
      </form>
    </div>
  );
};

export default ContactPage;
