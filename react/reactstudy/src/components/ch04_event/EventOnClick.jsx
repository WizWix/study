import { Component } from 'react';

class EventOnClick extends Component {
  handleClick = (param) => {
    if (typeof param !== 'string') param = 'Click ??';
    console.log('param:', param)
  };

  render() {
    return (
      <>
        <button onClick={e => this.handleClick('click button')}>클릭</button>
        <div onClick={e => this.handleClick('click div')}>클릭</div>
        <a onClick={e => this.handleClick('click a')} href='#/'>클릭</a>
      </>
    );
  }
}

export default EventOnClick;
