import React from 'react';
import ReactDOM from 'react-dom/client';
import './normalize.css';
import './index.css';
import { Ch17Redux2 } from './app/Ch17Redux';

const root = ReactDOM.createRoot(document.getElementById('root'));
root.render(
  <React.StrictMode>
    <Ch17Redux2 />
  </React.StrictMode>
);
