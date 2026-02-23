import axios from 'axios';
import { useEffect, useState } from 'react';

export function ReactProxy() {
  const [message, setMessage] = useState('Loading...');

  useEffect(() => {
    axios
      .get('/users')
      .then((res) => {
        setMessage(res.data.message);
      })
      .catch((err) => {
        console.error('Error fetch data:', err);
        setMessage('Failed to load data');
      });
  }, []);

  return (
    <div>
      <h1>API Response:</h1>
      <p>{message}</p>
    </div>
  )
}
