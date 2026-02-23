import { Component } from 'react';

class CounterClass extends Component {
  constructor(props) {
    super(props)
    this.state = { count: 0 };
  }

  componentDidMount() {
    console.log(`현재 count는 ${this.state.count}입니다.`);
  }

  componentDidUpdate(prevProps, prevState) {
    if (prevState.count !== this.state.count) {
      console.log(`현재 count는 ${this.state.count}입니다.`);
    }
  }

  increase = () => {
    this.setState({ count: this.state.count + 1 })
  }

  render() {
    return (
      <div>
        <p>Count: {this.state.count}</p>
        <button onClick={this.increase}>증가</button>
      </div>
    );
  }
}

export default CounterClass;
