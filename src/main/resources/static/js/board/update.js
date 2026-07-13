const updateForm = document.querySelector('#updateForm');

updateForm.addEventListener('submit', function (event) {
    event.preventDefault();

    if (!chkData("#boardName", "작성자명을")) return;
    if (!chkData("#boardTitle", "제목을")) return;
    if (!chkData("#boardContent", "내용을")) return;

    formSubmit("updateForm", "post", `/board/${boardNumber}/update`);

});