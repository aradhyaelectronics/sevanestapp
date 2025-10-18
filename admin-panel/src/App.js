
import React, { useState, useEffect } from 'react';
import { BrowserRouter as Router, Switch, Route, Link, Redirect } from 'react-router-dom';
import { AppBar, Toolbar, Typography, Drawer, List, ListItem, ListItemText, Box } from '@mui/material';

import Dashboard from './pages/Dashboard';
import Users from './pages/Users';
import Products from './pages/Products';
import Subscriptions from './pages/Subscriptions';
import Content from './pages/Content';
import Withdrawals from './pages/Withdrawals';
import Login from './pages/Login';

const drawerWidth = 240;

function App() {
  const [isAuthenticated, setIsAuthenticated] = useState(false);

  useEffect(() => {
    const token = localStorage.getItem('token');
    if (token) {
      setIsAuthenticated(true);
    }
  }, []);

  const setAuth = (boolean) => {
    setIsAuthenticated(boolean);
  };

  const PrivateRoute = ({ component: Component, ...rest }) => (
    <Route
      {...rest}
      render={(props) =>
        isAuthenticated ? <Component {...props} /> : <Redirect to="/login" />
      }
    />
  );

  if (!isAuthenticated) {
    return <Login setAuth={setAuth} />;
  }

  return (
    <Router>
      <Box sx={{ display: 'flex' }}>
        <AppBar position="fixed" sx={{ width: `calc(100% - ${drawerWidth}px)`, ml: `${drawerWidth}px` }}>
          <Toolbar>
            <Typography variant="h6" noWrap>
              Sevanest Admin Panel
            </Typography>
          </Toolbar>
        </AppBar>
        <Drawer
          variant="permanent"
          sx={{ width: drawerWidth, flexShrink: 0, '& .MuiDrawer-paper': { width: drawerWidth, boxSizing: 'border-box' } }}
        >
          <Toolbar />
          <Box sx={{ overflow: 'auto' }}>
            <List>
              <ListItem button component={Link} to="/">
                <ListItemText primary="Dashboard" />
              </ListItem>
              <ListItem button component={Link} to="/users">
                <ListItemText primary="Users" />
              </ListItem>
              <ListItem button component={Link} to="/products">
                <ListItemText primary="Products" />
              </ListItem>
              <ListItem button component={Link} to="/subscriptions">
                <ListItemText primary="Subscriptions" />
              </ListItem>
              <ListItem button component={Link} to="/content">
                <ListItemText primary="Content" />
              </ListItem>
              <ListItem button component={Link} to="/withdrawals">
                <ListItemText primary="Withdrawals" />
              </ListItem>
            </List>
          </Box>
        </Drawer>
        <Box component="main" sx={{ flexGrow: 1, p: 3, mt: 8 }}>
          <Switch>
            <PrivateRoute exact path="/" component={Dashboard} />
            <PrivateRoute path="/users" component={Users} />
            <PrivateRoute path="/products" component={Products} />
            <PrivateRoute path="/subscriptions" component={Subscriptions} />
            <PrivateRoute path="/content" component={Content} />
            <PrivateRoute path="/withdrawals" component={Withdrawals} />
            <Route path="/login">
              <Redirect to="/" />
            </Route>
          </Switch>
        </Box>
      </Box>
    </Router>
  );
}

export default App;
