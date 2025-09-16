import React from 'react';
import { Container, Button, Typography, Box, Paper } from '@mui/material';
import GitHubIcon from '@mui/icons-material/GitHub'; // Import GitHub icon

const LoginPage = () => {
  const handleLogin = () => {
    window.location.href = 'http://localhost:8083/oauth2/authorization/github';
  };

  return (
    <Box
      sx={{
        minHeight: '100vh',
        display: 'flex',
        justifyContent: 'center',
        alignItems: 'center',
        // Gradient Background
        background: 'linear-gradient(135deg, #6a11cb 0%, #2575fc 100%)',
        color: 'white', // Ensure text is readable on dark background
      }}
    >
      <Container maxWidth="xs">
        <Paper 
          elevation={12} 
          sx={{ 
            p: 5, 
            borderRadius: '16px', 
            textAlign: 'center', 
            bgcolor: 'rgba(255, 255, 255, 0.95)', // Slightly transparent white
            boxShadow: '0px 10px 30px rgba(0, 0, 0, 0.2)', // Deeper shadow
            backdropFilter: 'blur(5px)', // Subtle blur effect for background
            color: 'text.primary', // Use theme's primary text color
          }}
        >
          <GitHubIcon sx={{ fontSize: 60, mb: 2, color: '#333' }} /> {/* Larger GitHub icon */}
          <Typography component="h1" variant="h4" gutterBottom sx={{ fontWeight: 700, color: '#333' }}>
            Unit Test Genie
          </Typography>
          <Typography variant="body1" sx={{ mb: 4, color: '#555' }}>
            Unleash the power of AI to generate comprehensive unit tests for your code.
            Login with GitHub to access your repositories.
          </Typography>
          <Button
            variant="contained"
            color="primary"
            size="large" // Larger button
            startIcon={<GitHubIcon />} // Icon inside the button
            onClick={handleLogin}
            sx={{
              mt: 2,
              py: 1.5, // Padding top/bottom
              px: 3,   // Padding left/right
              borderRadius: '25px', // Rounded corners for the button
              fontWeight: 600,
              textTransform: 'none', // Prevent uppercase
              background: 'linear-gradient(45deg, #FE6B8B 30%, #FF8E53 90%)', // Button gradient
              '&:hover': {
                background: 'linear-gradient(45deg, #FF8E53 30%, #FE6B8B 90%)',
                boxShadow: '0 3px 5px 2px rgba(255, 105, 135, .3)',
              },
            }}
          >
            Login with GitHub
          </Button>
        </Paper>
      </Container>
    </Box>
  );
};

export default LoginPage;