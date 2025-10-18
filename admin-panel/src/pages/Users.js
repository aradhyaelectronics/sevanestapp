
import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Paper, Button, Chip } from '@mui/material';

const API_URL = 'http://localhost:5000/api';

function Users() {
  const [users, setUsers] = useState([]);

  const fetchUsers = async () => {
    const token = localStorage.getItem('token');
    try {
      const res = await axios.get(`${API_URL}/admin/users`, {
        headers: { 'x-auth-token': token }
      });
      setUsers(res.data);
    } catch (err) {
      console.error('Failed to fetch users', err);
    }
  };

  useEffect(() => {
    fetchUsers();
  }, []);

  const handleApproveKyc = async (userId) => {
    const token = localStorage.getItem('token');
    try {
      await axios.put(`${API_URL}/admin/users/${userId}/approve-kyc`, {},
        {
          headers: { 'x-auth-token': token }
        }
      );
      fetchUsers(); // Refresh the list
    } catch (err) {
      console.error('Failed to approve KYC', err);
    }
  };

  return (
    <div>
      <h2>Users & Service Partners</h2>
      <TableContainer component={Paper}>
        <Table>
          <TableHead>
            <TableRow>
              <TableCell>Name</TableCell>
              <TableCell>Email</TableCell>
              <TableCell>Role</TableCell>
              <TableCell>KYC Status</TableCell>
              <TableCell>Action</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {users.map((user) => (
              <TableRow key={user._id}>
                <TableCell>{user.name}</TableCell>
                <TableCell>{user.email}</TableCell>
                <TableCell>
                  <Chip label={user.role} color={user.role === 'Service Partner' ? 'primary' : 'default'} />
                </TableCell>
                <TableCell>{user.kycStatus || 'N/A'}</TableCell>
                <TableCell>
                  {user.role === 'Service Partner' && user.kycStatus === 'Pending' && (
                    <Button variant="contained" color="success" onClick={() => handleApproveKyc(user._id)}>
                      Approve KYC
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

export default Users;
