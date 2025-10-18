
import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Paper, Button } from '@mui/material';

const API_URL = 'http://localhost:5000/api';

function Withdrawals() {
  const [requests, setRequests] = useState([]);

  const fetchRequests = async () => {
    const token = localStorage.getItem('token');
    try {
      const res = await axios.get(`${API_URL}/admin/withdrawals`, { headers: { 'x-auth-token': token } });
      setRequests(res.data);
    } catch (err) {
      console.error('Failed to fetch withdrawal requests', err);
    }
  };

  useEffect(() => {
    fetchRequests();
  }, []);

  const handleApprove = async (requestId) => {
    const token = localStorage.getItem('token');
    try {
      await axios.put(`${API_URL}/admin/withdrawals/${requestId}/approve`, {}, { headers: { 'x-auth-token': token } });
      fetchRequests(); // Refresh the list
    } catch (err) {
      console.error('Failed to approve request', err);
    }
  };

  return (
    <div>
      <h2>Withdrawal Requests</h2>
      <TableContainer component={Paper}>
        <Table>
          <TableHead>
            <TableRow>
              <TableCell>Partner Name</TableCell>
              <TableCell>Email</TableCell>
              <TableCell>Amount</TableCell>
              <TableCell>Date</TableCell>
              <TableCell>Action</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {requests.map((req) => (
              <TableRow key={req._id}>
                <TableCell>{req.partnerId.name}</TableCell>
                <TableCell>{req.partnerId.email}</TableCell>
                <TableCell>₹{req.amount}</TableCell>
                <TableCell>{new Date(req.createdAt).toLocaleDateString()}</TableCell>
                <TableCell>
                  {req.status === 'pending' && (
                    <Button variant="contained" color="success" onClick={() => handleApprove(req._id)}>
                      Approve
                    </Button>
                  )}
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </TableContainer>
    </div>
  );
}

export default Withdrawals;
