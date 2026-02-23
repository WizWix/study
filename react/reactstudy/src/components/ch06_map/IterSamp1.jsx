function IterSamp1() {
  const names = [
    { id: 1, text: '눈사람' },
    { id: 2, text: '얼음' },
    { id: 3, text: '눈' },
    { id: 4, text: '바람' },
  ];

  return (
    <ul>
      {names.map((n) => (
        <li key={n.id}>{n.text}</li>
      ))}
    </ul>
  );
}

export default IterSamp1;
