import React, { useEffect, useState } from 'react';
import {
  Typography,
  CircularProgress,
  List,
  ListItem,
  ListItemButton,
  ListItemText,
  Paper,
  Box,
} from '@mui/material';
import axios from '../api/axios'; // Make sure this path is correct

const RepoSelector = ({ onSelectRepo }) => {
  const [repos, setRepos] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    const fetchRepos = async () => {
      try {
        // The API call to fetch repositories
        const response = await axios.get('/api/user/repos');
        setRepos(response.data);
      } catch (err) {
        // If the call fails, show an error message
        setError('Failed to fetch repositories. Please try logging in again.');
      } finally {
        setLoading(false);
      }
    };
    fetchRepos();
  }, []); // The empty array means this runs only once on component mount

  if (loading) {
    return (
      <Box sx={{ display: 'flex', justifyContent: 'center', mt: 4 }}>
        <CircularProgress />
      </Box>
    );
  }

  if (error) {
    return (
      <Box sx={{ mt: 4, p: 2, bgcolor: 'error.main', color: 'error.contrastText', borderRadius: 1 }}>
        <Typography>{error}</Typography>
      </Box>
    );
  }

  return (
    <Paper elevation={3} sx={{ mt: 4, p: 2 }}>
      <Typography variant="h6" gutterBottom>
        Your GitHub Repositories
      </Typography>
      {repos.length === 0 ? (
        <Typography variant="body1">No repositories found.</Typography>
      ) : (
        <List>
          {repos.map((repo) => (
            <ListItem key={repo.name} disablePadding>
              <ListItemButton onClick={() => onSelectRepo(repo)}>
                <ListItemText primary={repo.name} secondary={repo.html_url} />
              </ListItemButton>
            </ListItem>
          ))}
        </List>
      )}
    </Paper>
  );
};

export default RepoSelector;