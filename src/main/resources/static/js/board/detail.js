/*
const updateFormBtn = document.querySelector("#updateFormBtn");
const boardDeleteBtn = document.querySelector("#boardDeleteBtn");

updateFormBtn.addEventListener("click", function () {
    const boardNumber = document.querySelector("#boardNumber").value;
    locationProcess(`/board/${boardNumber}/update`);
});

boardDeleteBtn.addEventListener("click", function () {
    if (!confirm("게시글을 삭제하시겠습니까?")) {
        return;
    }
    formSubmit("dataForm", "post", "/board/delete");
});
*/


let actionType = "";

const passwordFormArea = document.querySelector ("#passwordFormArea");
const passwordForm = document.querySelector("#passwordForm");
const boardPasswdInput = document.querySelector("#boardPasswd");
const messageEl = document.querySelector("#message");
const boardNumberInput = document.querySelector("#boardNumber");

const resetPasswordMessage = () => {
    messageEl.classList.remove("board-msg-error-color");
    messageEl.classList.add("board-msg-default-color");
    messageEl.textContent = "작성 시 입력한 비밀번호를 입력해 주세요.";
};

const hidePasswordForm = () => {
    passwordFormArea.hidden = true;
    boardNumberInput.value = "";
    messageEl.textContent = "";
    actionType = "";
};

const showPasswordForm = () => {
    passwordFormArea.hidden = false;
    resetPasswordMessage();
    boardPasswdInput.focus();
};

document.querySelector("#updateFormBtn").addEventListener("click", function () {
   actionType = "update";
   showPasswordForm();
});

document.querySelector("#boardDeleteBtn").addEventListener("click", function () {
    actionType = "delete";
    showPasswordForm();
});

boardPasswdInput.addEventListener("input", function () {
    resetPasswordMessage()
});

document.querySelector("#passwordBtn").addEventListener("click", function () {
    if (!dataCheck("#boardPasswd", "#message", "비밀번호를")) {
        return;
    }

    const formData = new FormData(passwordForm);

    fetch("/board/password-confirm", {
        method: "POST",
        body: formData
    })
        .then(response => {
            if (!response.ok) {
                throw new Error("비밀번호 확인 요청에 실패했습니다.");
            }

            return response.json();
        })
        .then(result => {
            if (!result) {
                messageEl.textContent = "작성 시 입력한 비밀번호가 일치하지 않습니다.";
                messageEl.classList.remove("board-msg-default-color");
                messageEl.classList.add("board-msg-error-color");
                boardPasswdInput.select();
                return;
            }
            messageEl.textContent = "";
            const boardNumber = boardNumberInput.value;

            if (actionType === "update") {
                locationProcess(`/board/${boardNumber}/update`);
            } else if (actionType === "delete") {
                if (confirm("정말 삭제하시겠습니까?")) {
                    formSubmit("dataForm", "post", "/board/delete");
                }
            }
        })
        .catch(error => {
            console.error(error);
            alert("시스템 오류입니다. 관리자에게 문의하세요.");
        });
});

document.querySelector("#passwordCancelBtn").addEventListener("click", function () {
    hidePasswordForm();
});
