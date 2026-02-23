import React, { Component } from 'react';

class Ref1 extends Component {
  constructor(props) {
    super(props);
    this.inputRef = React.createRef();
  }

  refFocus = (e) => {
    this.inputRef.current.focus();
  };

  jsFocus() {
    document.getElementById('iid').focus();
  }

  render() {
    return (
      <>
        <input id="iid" ref={this.inputRef} />
        <input type="button" value="Ref Focus" onClick={this.refFocus} />
        <input type="button" value="JS Focus" onClick={this.jsFocus} />
      </>
    );
  }
}

export default Ref1;
