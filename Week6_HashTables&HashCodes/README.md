# Week 6: HashTables and HashCodes

## Individual Problems 

### 1. Exersise 5.1
### A certain university assigns each of its students student numbers the first time they register for any course. These numbers are sequential integers that started at 0 many years ago and are now in the millions. Suppose we have a class of one hundred first year students and we want to assign them hash codes based on their student numbers. Does it make more sense to use the first two digits or the last two digits of their student number? Justify your answer.

#### It makes more sense to use the last two digits of the student numbers. Since student numbers are assigned sequentially, many first-year students will have registered around the same time and will likely have similar first two digits. Using the first two digits would result in more hash collisions. The last two digits change with each new student number, allowing the hash codes to be more evenly distributed between 00 and 99. This reduces the likelihood of collisions and makes the hash table more efficient.

### Exercise 5.5 
### Consider the following simplified version of the code for adding an element $ \mathtt{x}$ to a LinearHashTable, which simply stores $ \mathtt{x}$ in the first $ \mathtt{null}$ array entry it finds. Explain why this could be very slow by giving an example of a sequence of $ O(\ensuremath{\mathtt{n}})$ $ \mathtt{add(x)}$, $ \mathtt{remove(x)}$, and $ \mathtt{find(x)}$ operations that would take on the order of $ \ensuremath{\mathtt{n}}^2$ time to execute.
   
    boolean addSlow(T x) {
        if (2*(q+1) > t.length) resize(); // max 50% occupancy
        int i = hash(x);
        while (t[i] != null) {
            if (t[i] != del && x.equals(t[i])) return false;
            i = (i == t.length-1) ? 0 : i + 1; // increment i
        }
        t[i] = x;
        n++; q++;
        return true;
    }