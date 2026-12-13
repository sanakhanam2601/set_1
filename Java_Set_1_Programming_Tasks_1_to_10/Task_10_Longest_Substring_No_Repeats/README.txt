10 Longest Substring No Repeats

Sample output:
Longest Substring Length = 3

Explanation:
Use a sliding window and store each character's latest index in a HashMap. When a repeated character is inside the current window, move the start just after its previous position.
