function Spread() {
  const arr1 = [1, 2, 3];
  const arr2 = [...arr1, 4, 5];

  const usr = {
    name: 'Serbible',
    age: 30
  };
  const extusr = {
    ...usr,
    city: 'Seoul'
  };

  const UserCard = (props) => {
    return (
      <div>
        <h3>User Info</h3>
        <p>이름: {props.name}</p>
        <p>나이: {props.age}</p>
        <p>도시: {props.city}</p>
      </div>
    );
  }

  return (
    <div>
      <h1>전개 연산자(...) 예제</h1>
      <p>배열: {arr2}</p>
      <UserCard {...extusr}></UserCard>
    </div>
  );
}

export default Spread;
