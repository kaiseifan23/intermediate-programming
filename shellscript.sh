echo "What is your name"
read name
sleep 1
echo "What is your favorite ice cream flavor?"
read icecream
sleep 1
say -v Fred "Hi $name, welcome to shellscript. My favorite ice cream 
flavor is also $icecream! How cool!"
sleep 1
say -v Junior "Haha $name, I have hacked you and discovered your user name 
name-I have listed this knowledge on the terminal below."
sleep 1
whoami
sleep 1
echo "Did I hack your correct user name? Type y if yes and n if no."
read answer 
if [ $answer = "y" ]
then
	say -v Daniel "My hacking skills are very good"
else 
	say -v Daniel "Nooo, I thought I did it correctly"
fi
sleep 2
echo "Your time with me has ended, the official exit time is:"
sleep 1 
date
sleep 3
say -v Tessa "Sike I'm BACK"
sleep 2
Say -r 250 "You're  getting hacked You're getting hacked You're getting 
hacked You're getting hacked You're getting hacked You're getting 
hackeddddddd" 

