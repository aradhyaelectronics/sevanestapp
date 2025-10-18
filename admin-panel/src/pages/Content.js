
import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { Button, TextField, Container, Typography, Box, Select, MenuItem, FormControl, InputLabel } from '@mui/material';

const API_URL = 'http://localhost:5000/api';

function Content() {
  const [page, setPage] = useState('about');
  const [title, setTitle] = useState('');
  const [content, setContent] = useState('');

  useEffect(() => {
    fetchContent(page);
  }, [page]);

  const fetchContent = async (pageCode) => {
    const token = localStorage.getItem('token');
    try {
      const res = await axios.get(`${API_URL}/static/${pageCode}`, {
        headers: { 'x-auth-token': token }
      });
      setTitle(res.data.title);
      setContent(res.data.content);
    } catch (err) {
      console.error(`Failed to fetch ${pageCode}`, err);
      // Initialize with empty strings if not found
      setTitle('');
      setContent('');
    }
  };

  const handleSave = async () => {
    const token = localStorage.getItem('token');
    try {
      await axios.post(`${API_URL}/admin/static/${page}`, { title, content }, {
        headers: { 'x-auth-token': token }
      });
      alert('Content saved successfully!');
    } catch (err) {
      console.error('Failed to save content', err);
      alert('Error saving content!');
    }
  };

  return (
    <Container>
      <Typography variant="h4" gutterBottom>Manage Static Content</Typography>
      <FormControl fullWidth sx={{ mb: 3 }}>
        <InputLabel>Page</InputLabel>
        <Select
          value={page}
          label="Page"
          onChange={(e) => setPage(e.target.value)}
        >
          <MenuItem value={'about'}>About Us</MenuItem>
          <MenuItem value={'terms'}>Terms & Conditions</MenuItem>
          <MenuItem value={'policy'}>Privacy Policy</MenuItem>
        </Select>
      </FormControl>

      <TextField
        label="Page Title"
        fullWidth
        value={title}
        onChange={(e) => setTitle(e.target.value)}
        sx={{ mb: 3 }}
      />

      <TextField
        label="Page Content"
        fullWidth
        multiline
        rows={15}
        value={content}
        onChange={(e) => setContent(e.target.value)}
        sx={{ mb: 3 }}
      />

      <Button variant="contained" color="primary" onClick={handleSave}>
        Save Content
      </Button>
    </Container>
  );
}

export default Content;
