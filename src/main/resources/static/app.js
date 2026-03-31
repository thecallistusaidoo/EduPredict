let pieChart;
let barChart;
let attendanceChart;
let gradeChart;
let scoreChart;

let allPredictions = [];
let filteredPredictions = [];
let currentLimit = 25;
let selectedFile = null;

document.addEventListener("DOMContentLoaded", () => {
    document.getElementById("searchInput").addEventListener("input", filterPredictions);
    document.getElementById("filterSelect").addEventListener("change", filterPredictions);
    document.getElementById("viewMoreBtn").addEventListener("click", viewMore);

    const fileInput = document.getElementById("csvFile");
    const dropZone = document.getElementById("dropZone");
    const selectedFileName = document.getElementById("selectedFileName");

    fileInput.addEventListener("change", () => {
        if (fileInput.files.length > 0) {
            selectedFile = fileInput.files[0];
            selectedFileName.textContent = selectedFile.name;
        }
    });

    dropZone.addEventListener("dragover", (e) => {
        e.preventDefault();
        dropZone.classList.add("dragover");
    });

    dropZone.addEventListener("dragleave", () => {
        dropZone.classList.remove("dragover");
    });

    dropZone.addEventListener("drop", (e) => {
        e.preventDefault();
        dropZone.classList.remove("dragover");

        if (e.dataTransfer.files.length > 0) {
            const file = e.dataTransfer.files[0];

            if (!file.name.toLowerCase().endsWith(".csv")) {
                showError("Only CSV files are allowed.");
                return;
            }

            selectedFile = file;
            selectedFileName.textContent = file.name;
            clearError();
        }
    });

    toggleEmptyState(true);
});

function uploadFile() {
    const fileInput = document.getElementById("csvFile");
    const file = selectedFile || fileInput.files[0];

    if (!file) {
        showError("Please choose a CSV file first.");
        return;
    }

    if (!file.name.toLowerCase().endsWith(".csv")) {
        showError("Only CSV files are allowed.");
        return;
    }

    showLoading(true);
    clearError();

    const formData = new FormData();
    formData.append("file", file);

    fetch("/api/predict", {
        method: "POST",
        body: formData
    })
    .then(async response => {
        const data = await response.json();

        if (!response.ok || !data.success) {
            throw new Error(data.message || "Prediction request failed.");
        }

        return data;
    })
    .then(data => {
        allPredictions = data.predictions || [];
        filteredPredictions = [...allPredictions];
        currentLimit = 25;

        renderSummary(data.summary);
        renderModelInfo(data.modelInfo);
        populateTable();
        drawAllCharts(allPredictions);
        toggleViewMoreButton();
        toggleEmptyState(allPredictions.length === 0);
    })
    .catch(error => {
        showError(error.message);
        toggleEmptyState(true);
    })
    .finally(() => {
        showLoading(false);
    });
}

function renderSummary(summary) {
    document.getElementById("totalStudents").textContent = summary?.totalStudents ?? 0;
    document.getElementById("passCount").textContent = summary?.passCount ?? 0;
    document.getElementById("failCount").textContent = summary?.failCount ?? 0;
    document.getElementById("passRate").textContent = `${(summary?.passRate ?? 0).toFixed(2)}%`;
    document.getElementById("avgAttendance").textContent = (summary?.avgAttendance ?? 0).toFixed(2);
    document.getElementById("avgGrade").textContent = (summary?.avgGrade ?? 0).toFixed(2);
    document.getElementById("riskCount").textContent = countAtRiskStudents(allPredictions);
}

function renderModelInfo(modelInfo) {
    document.getElementById("modelName").textContent = modelInfo?.modelName ?? "-";
    document.getElementById("trainingRecords").textContent = modelInfo?.trainingRecords ?? 0;
    document.getElementById("accuracy").textContent = `${(modelInfo?.accuracy ?? 0).toFixed(2)}%`;
}

function populateTable() {
    const tableBody = document.querySelector("#resultTable tbody");
    tableBody.innerHTML = "";

    const visibleRows = filteredPredictions.slice(0, currentLimit);

    visibleRows.forEach(item => {
        const predictionClass = item.prediction === "Pass" ? "pass-text" : "fail-text";
        const risk = getRiskLevel(item);
        const riskClass =
            risk === "High" ? "risk-high" :
            risk === "Medium" ? "risk-medium" : "risk-low";

        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${item.studentId}</td>
            <td>${item.attendance}</td>
            <td>${item.grade}</td>
            <td>${item.testScore}</td>
            <td class="${predictionClass}">${item.prediction}</td>
            <td class="${riskClass}">${risk}</td>
        `;
        tableBody.appendChild(row);
    });

    document.getElementById("shownCount").textContent =
        `${Math.min(currentLimit, filteredPredictions.length)} of ${filteredPredictions.length}`;

    toggleEmptyState(filteredPredictions.length === 0);
}

function getRiskLevel(student) {
    if (student.prediction === "Fail") return "High";
    if (student.attendance < 60 || student.grade < 60 || student.testScore < 60) return "Medium";
    return "Low";
}

function countAtRiskStudents(data) {
    return data.filter(student => getRiskLevel(student) !== "Low").length;
}

function filterPredictions() {
    const searchValue = document.getElementById("searchInput").value.toLowerCase();
    const filterValue = document.getElementById("filterSelect").value;

    filteredPredictions = allPredictions.filter(item => {
        const matchesSearch = item.studentId.toLowerCase().includes(searchValue);
        const matchesFilter = filterValue === "All" || item.prediction === filterValue;
        return matchesSearch && matchesFilter;
    });

    currentLimit = 25;
    populateTable();
    toggleViewMoreButton();
}

function viewMore() {
    currentLimit += 25;
    populateTable();
    toggleViewMoreButton();
}

function toggleViewMoreButton() {
    const btn = document.getElementById("viewMoreBtn");
    btn.style.display = filteredPredictions.length > currentLimit ? "inline-block" : "none";
}

function drawAllCharts(data) {
    const chartData = data.slice(0, 50);

    drawPieChart(data);
    drawBarChart(data);
    drawAttendanceChart(chartData);
    drawGradeChart(chartData);
    drawScoreChart(chartData);
}

function drawPieChart(data) {
    let pass = data.filter(s => s.prediction === "Pass").length;
    let fail = data.filter(s => s.prediction === "Fail").length;

    const ctx = document.getElementById("pieChart");

    if (pieChart) pieChart.destroy();

    pieChart = new Chart(ctx, {
        type: "pie",
        data: {
            labels: ["Pass", "Fail"],
            datasets: [{
                data: [pass, fail]
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false
        }
    });
}

function drawBarChart(data) {
    let pass = data.filter(s => s.prediction === "Pass").length;
    let fail = data.filter(s => s.prediction === "Fail").length;

    const ctx = document.getElementById("barChart");

    if (barChart) barChart.destroy();

    barChart = new Chart(ctx, {
        type: "bar",
        data: {
            labels: ["Pass", "Fail"],
            datasets: [{
                label: "Students",
                data: [pass, fail]
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false
        }
    });
}

function drawAttendanceChart(data) {
    const ctx = document.getElementById("attendanceChart");

    if (attendanceChart) attendanceChart.destroy();

    attendanceChart = new Chart(ctx, {
        type: "line",
        data: {
            labels: data.map(s => s.studentId),
            datasets: [{
                label: "Attendance (First 50 Students)",
                data: data.map(s => s.attendance),
                tension: 0.3
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false
        }
    });
}

function drawGradeChart(data) {
    const ctx = document.getElementById("gradeChart");

    if (gradeChart) gradeChart.destroy();

    gradeChart = new Chart(ctx, {
        type: "bar",
        data: {
            labels: data.map(s => s.studentId),
            datasets: [{
                label: "Grade (First 50 Students)",
                data: data.map(s => s.grade)
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false
        }
    });
}

function drawScoreChart(data) {
    const ctx = document.getElementById("scoreChart");

    if (scoreChart) scoreChart.destroy();

    scoreChart = new Chart(ctx, {
        type: "line",
        data: {
            labels: data.map(s => s.studentId),
            datasets: [{
                label: "Test Score (First 50 Students)",
                data: data.map(s => s.testScore),
                tension: 0.3
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false
        }
    });
}

function downloadCSV() {
    if (!filteredPredictions.length) {
        showError("No prediction data available.");
        return;
    }

    let csv = "studentId,attendance,grade,testScore,prediction,riskLevel\n";

    filteredPredictions.forEach(item => {
        csv += `${item.studentId},${item.attendance},${item.grade},${item.testScore},${item.prediction},${getRiskLevel(item)}\n`;
    });

    const blob = new Blob([csv], { type: "text/csv" });
    const url = window.URL.createObjectURL(blob);

    const a = document.createElement("a");
    a.href = url;
    a.download = "prediction-results.csv";
    document.body.appendChild(a);
    a.click();
    document.body.removeChild(a);
    window.URL.revokeObjectURL(url);
}

function toggleEmptyState(show) {
    const emptyState = document.getElementById("emptyState");
    const table = document.getElementById("resultTable");
    const viewMoreBtn = document.getElementById("viewMoreBtn");

    emptyState.style.display = show ? "block" : "none";
    table.style.display = show ? "none" : "table";
    if (viewMoreBtn) {
        viewMoreBtn.style.display = show ? "none" : viewMoreBtn.style.display;
    }
}

function showLoading(show) {
    document.getElementById("loadingSpinner").style.display = show ? "flex" : "none";
}

function showError(message) {
    const errorBox = document.getElementById("errorBox");
    errorBox.textContent = message;
    errorBox.style.display = "block";
}

function clearError() {
    const errorBox = document.getElementById("errorBox");
    errorBox.textContent = "";
    errorBox.style.display = "none";
}