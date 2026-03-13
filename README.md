This Java project shows immutability of an object created using the private and final keywords.

This also shows observence of the contact rule If:

u1.equals(u2) == true

Then:

u1.hashCode() MUST == u2.hashCode() 

equals() answers:
“Are these two objects logically the same?” In this it compares this two objects both logically.

hashCode() answers:
“Which hash bucket should this object go into?” 
It uses the formula: index = hashvalue % internalarraysize to get the index of the stored location.
