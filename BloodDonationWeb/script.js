function returnHome(){
    document.getElementById("content").innerHTML=`<h2>Welcome to Home page!</h2>
        <p>Click any of the option!</p>`
}

function showDonor(){
	document.getElementById("content").innerHTML=`
	<form action="showDonor" method="get">
		<input type="submit" value="View Donor">
	</form>`;
}

function showWillingness(){
	document.getElementById("content").innerHTML=`
	<form action="showWillingness" method="get">
		<input type="submit" value="View Willingness">
	</form>`;
}

function showReceiver(){
	document.getElementById("content").innerHTML=`
	<form action="showReceiver" method="get">
		<input type="submit" value="View Receiver">
	</form>`;
}

function showBloodReport(){
	document.getElementById("content").innerHTML=`
	<form action="showBloodReport" method="get">
		<input type="submit" value="View Blood Report">
	</form>`;
}

function addDonor(){
    document.getElementById("content").innerHTML=`
        <h2>Add Donor</h2>
        <form id="checkForm">
            <label>Are you from Willingness? (Y/N)</label>
            <select id="fromWillingness" required>
                <option value="">Select</option>
                <option value="Y">Yes</option>
                <option value="N">No</option>
            </select>
            <input type="button" value="Next" onclick="handleDonorChoice()">
        </form>
    `;
}

function handleDonorChoice(){
    var choice=document.getElementById("fromWillingness").value;
    if(choice==="Y"){
        document.getElementById("content").innerHTML=`
            <h2>Add Donor from Willingness</h2>
            <form action="addDonor" method="post">
                <input type="hidden" name="fromWillingness" value="Y">
                <label for="wid">Enter Willingness ID:</label>
                <input type="number" id="wid" name="wid" required>
                
                <label for="qty">Quantity:</label>
                <input type="number" id="qty" name="qty" required>
                
                <input type="submit" value="Submit">
            </form>
        `;
    }else{
        document.getElementById("content").innerHTML=`
            <h2>Add Donor</h2>
            <form action="addDonor" method="post">
                <input type="hidden" name="fromWillingness" value="N">

                <label for="name">Name:</label>
                <input type="text" id="name" name="name" required>

                <label for="age">Age:</label>
                <input type="number" id="age" name="age" required>

                <label for="bg">Blood Group:</label>
                <select id="bg" name="bg" required>
                    <option value="A+">A+</option>
                    <option value="A-">A-</option>
                    <option value="B+">B+</option>
                    <option value="B-">B-</option>
                    <option value="AB+">AB+</option>
                    <option value="AB-">AB-</option>
                    <option value="O+">O+</option>
                    <option value="O-">O-</option>
                </select>

                <label for="gender">Gender:</label>
                <select id="gender" name="gender" required>
                    <option value="Male">Male</option>
                    <option value="Female">Female</option>
                    <option value="Other">Other</option>
                </select>

                <label for="contact">Contact:</label>
                <input type="text" id="contact" name="contact" required>

                <label for="address">Address:</label>
                <input type="text" id="address" name="address" required>

                <label for="date">Date:</label>
                <input type="date" id="date" name="date" required>

                <label for="qty">Quantity:</label>
                <input type="number" id="qty" name="qty" required>

                <input type="submit" value="Submit">
            </form>
        `;
    }
}

function filter(){
	document.getElementById("content").innerHTML=`
	<h2>Filter Donor By Age</h2>
		<form action="filterDonor" id="donorForm" method="get>
			<label for="minage">Minimum Age:</label>
            <input type="number" id="minage" name="minage" required>
			<label for="maxage">Maximum Age:</label>
            <input type="number" id="maxage" name="maxage" required>
			<input type="submit">
		</form>
		
        
	`;
}

function addWillingness(){
    document.getElementById("content").innerHTML=`<h2>Add Willingness</h2>
    <form action="addWillingness" id="willingnessForm" method="post">
            <label for="name">Name:</label>
            <input type="text" id="name" name="name" required>

            <label for="age">Age:</label>
            <input type="number" id="age" name="age" required>

            <label for="bg">Blood Group:</label>
            <select id="bg" name="bg" required>
                <option value="A+">A+</option>
                <option value="A-">A-</option>
                <option value="B+">B+</option>
                <option value="B-">B-</option>
                <option value="AB+">AB+</option>
                <option value="AB-">AB-</option>
                <option value="O+">O+</option>
                <option value="O-">O-</option>
            </select>

            <label for="gender">Gender:</label>
            <select id="gender" name="gender" required>
                <option value="Male">Male</option>
                <option value="Female">Female</option>
                <option value="Other">Other</option>
            </select>

            <label for="contact">Contact:</label>
            <input type="text" id="contact" name="contact" required>

            <label for="address">Address:</label>
            <input type="text" id="address" name="address" required>

            <label for="date">Date:</label>
            <input type="date" id="date" name="date" required>
            <input type="submit" class="submit-btn">
        </form>`
}

function buyBlood(){
    document.getElementById("content").innerHTML=`<h2>Buy Blood:</h2>
        <form action="buyBlood" id="buyBloodForm" method="post">
            <label for="name">Name:</label>
            <input type="text" id="name" name="name" required>

            <label for="age">Age:</label>
            <input type="number" id="age" name="age" required>

            <label for="bg">Blood Group:</label>
            <select name="bg" id="bg" required>
                <option value="A+">A+</option>
                <option value="A-">A-</option>
                <option value="B+">B+</option>
                <option value="B-">B-</option>
                <option value="AB+">AB+</option>
                <option value="AB-">AB-</option>
                <option value="O+">O+</option>
                <option value="O-">O-</option>
            </select>

            <label for="gender">Gender:</label>
            <select name="gender" id="gender" required>
                <option value="Male">Male</option>
                <option value="Female">Female</option>
                <option value="Other">Other</option>
            </select>

            <label for="contact">Contact:</label>
            <input type="text" id="contact" name="contact" required>

            <label for="address">Address:</label>
            <input type="text" id="address" name="address" required>

            <label for="qty">Quantity:</label>
            <input type="number" id="qty" name="qty" required>

            <input type="submit" class="submit-btn">
        </form>`
}
