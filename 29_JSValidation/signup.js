function isFormHasValidData() {
    var v1 = document.getElementById("firstName").value;
    var v2 = document.getElementById("lastName").value;
    var v3 = document.getElementById("email").value;
    var v4 = document.getElementById("dateOfBirth").value;
    var v5 = document.getElementById("mobileNumber").value;
    if (v1 == "") {
        alert("First name should not be empty");
        return false;
    }
    if (v2 == "") {
        alert("Last Name should not be empty");
        return false;
    }
    if (v3 == "") {
        alert("email should not be empty");
        return false;
    }
    if (v4 == "") {
        alert("Date of birth should not be empty");
        return false;
    }
    if (v5 == "") {
        alert("mobile number should not be empty");
        return false;
    } else {
        alert("Ok");
        return true;
    }
}
function eraseData() {
    let result = confirm("are you sure you want to delete data ?");
    if (result) {
        return true;
    } else {
        return false;
    }
}
