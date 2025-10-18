
import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Paper, Button, TextField, Dialog, DialogActions, DialogContent, DialogTitle } from '@mui/material';

const API_URL = 'http://localhost:5000/api';

function Subscriptions() {
  const [plans, setPlans] = useState([]);
  const [open, setOpen] = useState(false);
  const [currentPlan, setCurrentPlan] = useState({ name: '', price: '', durationInDays: '' });

  const fetchPlans = async () => {
    const token = localStorage.getItem('token');
    try {
      const res = await axios.get(`${API_URL}/admin/subscriptions`, { headers: { 'x-auth-token': token } });
      setPlans(res.data);
    } catch (err) {
      console.error('Failed to fetch plans', err);
    }
  };

  useEffect(() => {
    fetchPlans();
  }, []);

  const handleSave = async () => {
    const token = localStorage.getItem('token');
    const method = currentPlan._id ? 'put' : 'post';
    const url = `${API_URL}/admin/subscriptions${currentPlan._id ? `/${currentPlan._id}` : ''}`;

    try {
      await axios[method](url, currentPlan, { headers: { 'x-auth-token': token } });
      fetchPlans();
      setOpen(false);
    } catch (err) {
      console.error('Failed to save plan', err);
    }
  };

  const handleDelete = async (id) => {
    const token = localStorage.getItem('token');
    try {
      await axios.delete(`${API_URL}/admin/subscriptions/${id}`, { headers: { 'x-auth-token': token } });
      fetchPlans();
    } catch (err) {
      console.error('Failed to delete plan', err);
    }
  };

  const openForm = (plan = { name: '', price: '', durationInDays: '' }) => {
    setCurrentPlan(plan);
    setOpen(true);
  };

  return (
    <div>
      <h2>Subscription Plans</h2>
      <Button variant="contained" onClick={() => openForm()}>Add New Plan</Button>
      <TableContainer component={Paper} sx={{ mt: 2 }}>
        <Table>
          <TableHead>
            <TableRow>
              <TableCell>Name</TableCell>
              <TableCell>Price</TableCell>
              <TableCell>Duration (Days)</TableCell>
              <TableCell>Actions</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {plans.map((plan) => (
              <TableRow key={plan._id}>
                <TableCell>{plan.name}</TableCell>
                <TableCell>₹{plan.price}</TableCell>
                <TableCell>{plan.durationInDays}</TableCell>
                <TableCell>
                  <Button onClick={() => openForm(plan)}>Edit</Button>
                  <Button color="error" onClick={() => handleDelete(plan._id)}>Delete</Button>
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </TableContainer>

      <Dialog open={open} onClose={() => setOpen(false)}>
        <DialogTitle>{currentPlan._id ? 'Edit' : 'Add'} Subscription Plan</DialogTitle>
        <DialogContent>
          <TextField autoFocus margin="dense" label="Plan Name" type="text" fullWidth value={currentPlan.name} onChange={(e) => setCurrentPlan({ ...currentPlan, name: e.target.value })} />
          <TextField margin="dense" label="Price" type="number" fullWidth value={currentPlan.price} onChange={(e) => setCurrentPlan({ ...currentPlan, price: e.target.value })} />
          <TextField margin="dense" label="Duration (Days)" type="number" fullWidth value={currentPlan.durationInDays} onChange={(e) => setCurrentPlan({ ...currentPlan, durationInDays: e.target.value })} />
        </DialogContent>
        <DialogActions>
          <Button onClick={() => setOpen(false)}>Cancel</Button>
          <Button onClick={handleSave}>Save</Button>
        </DialogActions>
      </Dialog>
    </div>
  );
}

export default Subscriptions;
