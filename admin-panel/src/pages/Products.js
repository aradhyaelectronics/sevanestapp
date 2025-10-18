
import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Paper, Button } from '@mui/material';

const API_URL = 'http://localhost:5000/api'; // Assuming the backend runs on port 5000

function Products() {
  const [products, setProducts] = useState([]);

  const fetchProducts = async () => {
    const token = localStorage.getItem('token');
    try {
      const res = await axios.get(`${API_URL}/admin/products`, {
        headers: { 'x-auth-token': token }
      });
      setProducts(res.data);
    } catch (err) {
      console.error('Failed to fetch products', err);
    }
  };

  useEffect(() => {
    fetchProducts();
  }, []);

  const handleApprove = async (productId) => {
    const token = localStorage.getItem('token');
    try {
      await axios.put(`${API_URL}/admin/products/${productId}/approve`, {},
        {
          headers: { 'x-auth-token': token }
        }
      );
      fetchProducts(); // Refresh the list
    } catch (err) {
      console.error('Failed to approve product', err);
    }
  };

  return (
    <div>
      <h2>Products Management</h2>
      <TableContainer component={Paper}>
        <Table>
          <TableHead>
            <TableRow>
              <TableCell>Name</TableCell>
              <TableCell>Price</TableCell>
              <TableCell>Status</TableCell>
              <TableCell>Action</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {products.map((product) => (
              <TableRow key={product._id}>
                <TableCell>{product.name}</TableCell>
                <TableCell>₹{product.price}</TableCell>
                <TableCell>{product.isApproved ? 'Approved' : 'Pending'}</TableCell>
                <TableCell>
                  {!product.isApproved && (
                    <Button variant="contained" color="primary" onClick={() => handleApprove(product._id)}>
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

export default Products;
