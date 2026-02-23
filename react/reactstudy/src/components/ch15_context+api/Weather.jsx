// https://www.weatherapi.com/docs/
// http://api.weatherapi.com/v1/forecast.json?key=d848f60d69e945b180464410261601&lang=ko&q=${city}&aqi=yes&days=3
// key: d848f60d69e945b180464410261601

import { useState } from 'react';

const API_KEY = 'd848f60d69e945b180464410261601';

export function WeatherApp() {
  const [city, setCity] = useState('');
  const [weatherData, setWeatherData] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const fetchWeather = async () => {
    if (!city) return;
    setLoading(true);
    setError('');

    try {
      const response = await fetch(`http://api.weatherapi.com/v1/forecast.json?key=${API_KEY}&lang=ko&q=${city}&aqi=yes&days=3`);
      if (!response.ok) throw new Error('도시를 찾을 수 없거나 API 오류가 발생했습니다.');
      const data = await response.json();
      setWeatherData(data);
    } catch (err) {
      setError(err.message);
      setWeatherData(null);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ textAlign: 'center', padding: '50px' }}>
      <h1>⛅ 날씨 조회 앱</h1>
      <div style={{ marginBottom: '30px' }}>
        <input
          placeholder="도시명을 입력하세요 (예: Seoul)"
          value={city}
          onChange={(e) => setCity(e.target.value)}
          onKeyDown={(e) => e.key === 'Enter' && fetchWeather()}
          style={{ padding: '10px', width: '250px', borderRadius: '4px 0 0 4px', border: '1px solid #ccc' }}
        />
        <button onClick={fetchWeather} style={{ padding: '10px 20px', borderRadius: '0 4px 4px 0', border: '1px solid #007bff', backgroundColor: '#007bff', color: 'white', cursor: 'pointer' }}>
          🔍 검색
        </button>
      </div>
      <div style={{ display: 'flex', justifyContent: 'center', gap: '20px', flexWrap: 'wrap' }}>
        {loading && <p>로딩 중...</p>}
        {error && <p style={{ color: 'red' }}>❌ {error}</p>}
        {weatherData &&
          weatherData.forecast.forecastday.map((day) => (
            <div
              key={day.date}
              style={{
                border: '1px solid #ddd',
                borderRadius: '10px',
                padding: '20px',
                width: '200px',
                boxShadow: '0 4px 8px rgba(0,0,0,0.1)',
                backgroundColor: '#fff',
              }}
            >
              <h3 style={{ margin: '0 0 10px 0' }}>{day.date}</h3>
              <div style={{ marginBottom: '10px' }}>
                <img src={day.day.condition.icon} alt={day.day.condition.text} />
                <div style={{ fontWeight: 'bold' }}>{day.day.condition.text}</div>
              </div>
              <hr />
              <div style={{ fontSize: '0.9rem', textAlign: 'left', lineHeight: '1.6' }}>
                <div>🌡️ 최고: {day.day.maxtemp_c}°C</div>
                <div>❄️ 최저: {day.day.mintemp_c}°C</div>
                <div>💧 습도: {day.day.avghumidity}%</div>
                <div>🌫️ 미세먼지(PM2.5): {day.hour?.[0]?.air_quality?.pm2_5 ? `${day.hour[0].air_quality.pm2_5.toFixed(1)} µg/m³` : '데이터 없음'}</div>
              </div>
            </div>
          ))}
      </div>
    </div>
  );
}
