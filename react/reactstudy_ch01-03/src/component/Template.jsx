function Template() {
  const name = 'Serbible'
  const age = 30;
  const job = 'AI 전문가'
  const user = {
    city: '서울',
    hobby: '산책'
  }

  const greeting = `안녕하세요 제 이름은 ${name}이고 나이는 ${age}살이며 직업은 ${job}입니다.`;
  const greeting2 = `저는 ${user.city}에 살고 있고 취미는 ${user.hobby}입니다.`;

  return (
    <>
      <h1>템플릿 문자열 예제</h1>
      <p>{greeting}</p>
      <p>{greeting2}</p>
    </>
  );
}

export default Template;
