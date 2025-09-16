import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import axios from '../api/axios';
import { Container, Typography, Box, Button, CircularProgress } from '@mui/material';
import RepoSelector from '../components/RepoSelector';

const DashboardPage = () => {
  const [user, setUser] = useState(null);
  const [selectedRepo, setSelectedRepo] = useState(null);
  const [loadingUser, setLoadingUser] = useState(true);
  const navigate = useNavigate();

  useEffect(() => {
    const fetchUser = async () => {
      try {
        const response = await axios.get('/api/user');
        setUser(response.data);
      } catch (error) {
        console.error('Failed to fetch user data:', error);
        navigate('/login');
      } finally {
        setLoadingUser(false);
      }
    };
    fetchUser();
  }, [navigate]);

  const handleLogout = async () => {
    try {
      await axios.post('http://localhost:8083/logout');
      navigate('/login');
    } catch (error) {
      console.error('Logout failed:', error);
    }
  };

  const handleSelectRepo = (repo) => {
    setSelectedRepo(repo);
    // Here you would add logic to fetch files from the selected repo
  };

  if (loadingUser) {
    return (
      <Container maxWidth="sm">
        <Box sx={{ mt: 8, textAlign: 'center' }}>
          <CircularProgress />
          <Typography variant="h6" sx={{ mt: 2 }}>Loading user data...</Typography>
        </Box>
      </Container>
    );
  }

  return (
    <Container maxWidth="lg">
      <Box sx={{ mt: 8, display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <Typography component="h1" variant="h4" gutterBottom>
          Welcome, {user.login || user.name || user.id}!
        </Typography>
        <Button variant="outlined" color="secondary" onClick={handleLogout}>
          Logout
        </Button>
      </Box>
      <Box sx={{ mt: 4 }}>
        <Typography variant="body1">
          Select a repository from the list below to begin generating unit tests.
        </Typography>
      </Box>
      <RepoSelector onSelectRepo={handleSelectRepo} />
      
      {selectedRepo && (
        <Paper elevation={3} sx={{ mt: 4, p: 2 }}>
          <Typography variant="h6">Selected Repository: {selectedRepo.name}</Typography>
        </Paper>
      )}
    </Container>
  );
};

export default DashboardPage;