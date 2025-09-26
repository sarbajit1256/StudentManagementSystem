document.addEventListener("DOMContentLoaded", function () {
  const form = document.getElementById("studentForm");

  const addBtn = document.getElementById("addBtn");
  const updateBtn = document.getElementById("updateBtn");
  const deleteBtn = document.getElementById("deleteBtn");

  const std = document.getElementById("std");
  const rollNo = document.getElementById("roll_no");
  const admissionDate = document.getElementById("admission_date");

  // Create hidden input for original_std and original_roll_no
  let originalStdInput = document.createElement("input");
  originalStdInput.type = "hidden";
  originalStdInput.name = "original_std";
  originalStdInput.id = "original_std";
  form.appendChild(originalStdInput);

  let originalRollInput = document.createElement("input");
  originalRollInput.type = "hidden";
  originalRollInput.name = "original_roll_no";
  originalRollInput.id = "original_roll_no";
  form.appendChild(originalRollInput);

  // ✅ Set original values on page load (needed if pre-filling for update)
  originalStdInput.value = std.value;
  originalRollInput.value = rollNo.value;

  function setRequiredForAddOrUpdate() {
    std.required = true;
    rollNo.required = true;
    document.getElementById("name").required = true;
    document.getElementById("phone").required = true;
    admissionDate.required = true;
    document.getElementById("aadhaar_no").required = true;
    document.getElementById("father_name").required = true;
    document.getElementById("mother_name").required = true;
  }

  function clearRequiredFields() {
    std.required = false;
    rollNo.required = false;
    document.getElementById("name").required = false;
    document.getElementById("phone").required = false;
    admissionDate.required = false;
    document.getElementById("aadhaar_no").required = false;
    document.getElementById("father_name").required = false;
    document.getElementById("mother_name").required = false;
  }

  updateBtn.addEventListener("click", function () {
    // ✅ Set original values again on update click
    originalStdInput.value = std.value;
    originalRollInput.value = rollNo.value;
    setRequiredForAddOrUpdate();
  });

  addBtn.addEventListener("click", function () {
    // ✅ Clear original values for add operation
    originalStdInput.value = "";
    originalRollInput.value = "";
    setRequiredForAddOrUpdate();
  });

  deleteBtn.addEventListener("click", function (e) {
    clearRequiredFields();

    const delClass = document.getElementById("delete_std").value;
    const delRoll = document.getElementById("delete_roll_no").value;

    if (!delClass || !delRoll) {
      alert("⚠️ Please select Class and enter Roll No to delete.");
      e.preventDefault();
      return;
    }

    const confirmed = confirm("⚠️ Are you sure you want to delete this student?");
    if (!confirmed) {
      e.preventDefault();
    }
  });
});






