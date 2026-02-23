import { Component } from 'react';

class TimerClass extends Component {
  constructor(props) {
    super(props);
    this.state = { seconds: 0 };
    this.interval = null;
  }

  componentDidMount() {
    console.log('🧠 타이머 시작됨');
    this.interval = setInterval(() => {
      this.setState((prev) => ({ seconds: prev.seconds + 1 }));
    }, 1000);
  }

  componentDidUpdate(prevProps, prevState) {
    if (prevState.seconds !== this.state.seconds) {
      console.log(`🔄 seconds 업데이트: ${this.state.seconds}`);
    }
  }

  componentWillUnmount() {
    clearInterval(this.interval);
    console.log('🛑 타이머 종료됨');
  }

  render() {
    return <div>{this.state.seconds} 초</div>;
  }
}

export default TimerClass;
