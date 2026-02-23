import 'bootstrap/dist/css/bootstrap.min.css';
import { useState } from 'react';
import { Alert, Button, Card, CardBody, CardText, CardTitle, Container, Form, FormGroup, Input, Label, Modal, ModalBody, ModalFooter, ModalHeader } from 'reactstrap';
import Swal from 'sweetalert2';

export function BootstrapApp() {
  const [alertVisible, setAlertVisible] = useState(false);
  const [modalVisible, setModalVisible] = useState(false);

  const [formData, setFormData] = useState({ name: '', email: '' });

  const toggleAlert = () => setAlertVisible(!alertVisible);
  const toggleModal = () => setModalVisible(!modalVisible);

  const handleInputchange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    alert(`이름: ${formData.name}\n이메일: ${formData.email}`);
    setFormData({ name: '', email: '' });
    toggleModal();
  };

  const showSwalSuccess = () => {
    Swal.fire({
      title: '성공!',
      text: '작업이 완료되었습니다.',
      icon: 'success',
      confirmButtonText: '확인',
    });
  };
  const showSwalConfirmDelete = () => {
    Swal.fire({
      title: '삭제하시겠습니까?',
      text: '되돌릴 수 없습니다!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: '삭제',
      cancelButtonText: '취소',
    }).then((result) => {
      if (result.isConfirmed)
        Swal.fire({
          title: '삭제됨!',
          text: '항목이 삭제되었습니다.',
          icon: 'success',
          confirmButtonText: '확인',
        });
    });
  };
  const showSwalPromptName = () => {
    Swal.fire({
      title: '이름을 입력하세요',
      showCancelButton: true,
      confirmButtonText: '확인',
      cancelButtonText: '취소',
      input: 'text',
      preConfirm: (name) => {
        if (name)
          Swal.fire({
            title: `입력된 이름: ${name}`,
            confirmButtonText: '확인',
          });
      },
    });
  };

  return (
    <Container className="mt-5 p-4">
      <h1 className="mb-4">🎨 Reactstrap Demo</h1>
      <Button color="primary" className="mb-3" onClick={toggleAlert}>
        {alertVisible ? '알림 숨기기' : '알림 보이기'}
      </Button>
      <Alert color="info" isOpen={alertVisible} fade={false} toggle={toggleAlert}>
        이것은 Reactstrap Alert 컴포넌트입니다.
      </Alert>
      <Card>
        <CardBody>
          <CardTitle className="h5">Reactstrap Card</CardTitle>
          <CardText>Bootstrap 기반의 Card 컴포넌트입니다.</CardText>
          <Button onClick={toggleModal}>모달 열기</Button>
          <Modal isOpen={modalVisible} fade={false} toggle={toggleModal}>
            <ModalHeader>폼 입력</ModalHeader>
            <ModalBody>
              <Form onSubmit={handleSubmit}>
                <FormGroup>
                  <Label>이름</Label>
                  <Input value={formData.name} onChange={handleInputchange} />
                </FormGroup>
                <FormGroup>
                  <Label>이메일</Label>
                  <Input value={formData.email} onChange={handleInputchange} type="email" />
                </FormGroup>
              </Form>
            </ModalBody>
            <ModalFooter>
              <Button color="primary" onClick={handleSubmit}>
                제출
              </Button>
              <Button color="secondary" onClick={toggleModal}>
                취소
              </Button>
            </ModalFooter>
          </Modal>
        </CardBody>
      </Card>
      <h1>SweetAlert2</h1>
      <Button color="primary" onClick={showSwalSuccess} className="mx-1">
        성공 알림
      </Button>
      <Button color="primary" onClick={showSwalConfirmDelete} className="mx-1">
        삭제 확인
      </Button>
      <Button color="primary" onClick={showSwalPromptName} className="mx-1">
        이름 입력
      </Button>
    </Container>
  );
}
