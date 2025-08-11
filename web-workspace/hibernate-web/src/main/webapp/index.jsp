<html>
<head>
<style>
body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; /* Modern sans-serif font */
    background-color: #e0f2f7; /* Light blue-green for a calming background */
    display: flex; /* Use flexbox for layout control */
    flex-direction: column; /* Stack elements vertically */
    justify-content: center; /* Center content vertically */
    align-items: center; /* Center content horizontally */
    min-height: 100vh; /* Ensure the page takes full viewport height */
    margin: 0;
    padding: 20px;
    box-sizing: border-box; /* Include padding in element's total width/height */
}

h2 {
    color: #333; /* Darker text for better readability against a light background */
    text-align: center;
    margin-bottom: 30px;
    font-size: 2.5em; /* Slightly larger for impact */
    font-weight: 600; /* Medium bold */
    letter-spacing: -0.5px; /* Subtle letter spacing adjustment */
}

p {
    color: #555; /* Neutral dark gray for body text */
    text-align: center;
    margin-bottom: 20px;
    font-size: 1.1em;
    line-height: 1.6;
}

.button-container {
    display: flex; /* Arrange buttons side-by-side */
    gap: 20px; /* Space between the buttons */
    margin-top: 30px;
}

.button {
    background-color: #007bff; /* Primary blue for buttons */
    color: white;
    padding: 12px 25px; /* Adequate padding for a good touch target */
    font-size: 1.1em;
    border: none;
    border-radius: 8px; /* Slightly rounded corners for a modern feel */
    cursor: pointer;
    text-decoration: none; /* Remove underline from links */
    transition: background-color 0.3s ease, transform 0.2s ease; /* Smooth transition for hover effects */
    box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1); /* Subtle shadow for depth */
    display: inline-flex; /* Ensure content is centered inside the button */
    align-items: center;
    justify-content: center;
    min-width: 150px; /* Give buttons a consistent minimum width */
}

.button:hover {
    background-color: #0056b3; /* Darker blue on hover */
    transform: translateY(-2px); /* Slight lift effect on hover */
    box-shadow: 0 6px 10px rgba(0, 0, 0, 0.15); /* Enhanced shadow on hover */
}

.button:active {
    background-color: #004085; /* Even darker blue on click */
    transform: translateY(0); /* Button returns to original position on click */
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.link{
display: inline;
}
</style>
</head>
<body>
	<h2>Hibernate Application</h2>
	<br>
	<div class="link">
	<a href="register.html" class="button">Register User</a>
	<a href="employee.html" class="button">Add Employee</a>
	</div>
</body>
</html>





