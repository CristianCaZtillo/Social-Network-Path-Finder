import java.io.Serializable;

/**
 * A generic HashTable implementation using open addressing with linear probing.
 *
 * @param <K> the type of the keys
 * @param <V> the type of the values
 */
public class HashTable<K, V> implements Serializable{

	//-------------------------------------------------------------
	// DO NOT EDIT ANYTHING FOR THIS SECTION EXCEPT TO ADD JAVADOCS
	//-------------------------------------------------------------

	/**
	 * Represents a key and value pair stored in the hash table.
	 *
	 * @param <K> the type of the key
	 * @param <V> the type of the value
	 */
	private class TableEntry<K,V> implements Serializable{

		/**
		 * key variables.
		 */
		private K key;
		/**
		 * value variables.
		 */
		private V value;
	
		/**
		 * Constructs a TableEntry with the given key and value.
		 *
		 * @param key the key
		 * @param value the value
		 */
		public TableEntry(K key, V value) {
			this.key = key;
			this.value = value;
		}
	
		/**
		 * Returns the key of this entry.
		 *
		 * @return the key
		 */
		public K getKey() {
			return key;
		}
	
		/**
		 * Returns the value of this entry.
		 *
		 * @return the value
		 */
		public V getValue() {
			return value;
		}
	
		/**
		 * Returns a string of the entry in "key:value" format.
		 *
		 * @return a string of the entry
		 */
		public String toString() {
			return key.toString()+":"+value.toString();
		}
	}

	/**
	 * Array used to store the table entries.
	 */
	private TableEntry<K,V>[] storage;

	//-------------------------------------------------------------
	// END OF PROVIDED "DO NOT EDIT" SECTION 
	//-------------------------------------------------------------

	// ADD MORE PRIVATE MEMBERS HERE IF NEEDED!

	/**
	 * Number of elements in the hash table.
	 */
	private int mainSize;

	/**
	 * Array showing if a position is marked as a tombstone.
	 */
	private boolean[] tombStones;

	/**
	 * Constructs a hash table with the specific capacity.
	 *
	 * @param size the initial capacity of the hash table
	 */
	@SuppressWarnings("unchecked")
	public HashTable(int size) {

		storage = new TableEntry[size];
		tombStones = new boolean[size];
		this.mainSize = 0;
	}
	
	/**
	 * Returns the total capacity of the hash table.
	 *
	 * @return the capacity
	 */
	public int getCapacity() {
		return storage.length;
	}
	
	/**
	 * Returns the number of key and value pairs currently stored.
	 *
	 * @return the number of elements in the table
	 */
	public int size() {
		return mainSize;
	}
	
	/**
	 * Inserts or updates a key and value pair in the hash table.
	 *
	 * @param key the key 
	 * @param val the value that goes with the key
	 * @return true if update is successful and false if key or value is null
	 */
	public boolean put(K key, V val) {

		if (key == null || val == null){
			return false;
		}

		while (((double) mainSize / storage.length) >= .60){
			rehash(storage.length * 2);
		}

		int index = Math.abs(key.hashCode()) % storage.length;
		int tombStone = -1;

		while (storage[index] != null){
			if (isTombstone(index)){
				if (tombStone == -1){
					tombStone = index;
				}
			}
			else if (storage[index].getKey().equals(key)) {
				storage[index] = new TableEntry<>(key, val);
				return true;
			}
			index = (index + 1) % storage.length;
		}

		if (tombStone != -1){
			storage[tombStone] = new TableEntry<>(key, val);
		}
		else{
			storage[index] = new TableEntry<>(key, val);
		}
		mainSize++;

		return true;
	}

	/**
	 * Retrieves the value from the given key.
	 *
	 * @param key the key
	 * @return the value if found or null if the key is not there
	 */
	public V get(K key) {

		if (key == null){
			return null;
		}

		int index = Math.abs(key.hashCode()) % storage.length;
		int start = index;

		while (storage[index] != null){
			if (!isTombstone(index) && storage[index].getKey().equals(key)){
				return storage[index].getValue();
			}

			index = (index + 1) % storage.length;

        	if (index == start){
				break;
			}
		}

		return null; 
	}
	
	/**
	 * Checks whether a given index is marked as a tombstone.
	 *
	 * @param loc the index to check
	 * @return true if the index is a tombstone and false if not
	 */
	public boolean isTombstone(int loc) {
		return tombStones[loc]; 
	}

	/**
	 * Rehashes the table to a new size and add all old keys.
	 *
	 * @param size the new capacity
	 * @return true if rehashing was successful, false if the new size is too small
	 */
	@SuppressWarnings("unchecked")
	public boolean rehash(int size) {

		if (size < mainSize){
			return false;
		}

		TableEntry<K,V>[] oldStorage = storage;
		boolean[] oldTomb = tombStones;

		storage = new TableEntry[size];
		tombStones = new boolean[size];
		int oldSize = mainSize;
		mainSize = 0;

		for (int i = 0; i < oldStorage.length; i++){
			if (oldStorage[i] != null && !oldTomb[i]){
				put(oldStorage[i].getKey(), oldStorage[i].getValue());
			}
		}
	
		return true;
	}
	
	/**
	 * Removes the entry associated with the given key.
	 *
	 * @param key the key to remove
	 * @return the value from the removed key or null if not found
	 */
	public V remove(K key) {
		if (key == null){
			return null;
		}

		int index = Math.abs(key.hashCode()) % storage.length;
		int start = index;

		while (storage[index] != null || tombStones[index]){
			if (storage[index]!= null && !tombStones[index] && storage[index].getKey().equals(key)){
				
				V value = storage[index].getValue();
				storage[index] = null; 
				tombStones[index] = true;
				mainSize--;

				return value;
			}

			index = (index + 1) % storage.length;

			if (index == start){
				break;
			}
		}

		return null; 
	}

	//-------------------------------------------------------------
	// PROVIDED METHODS BELOW 
	// DO NOT EDIT ANYTHING FOR THIS SECTION EXCEPT TO ADD JAVADOCS
	//-------------------------------------------------------------
	
	/**
	 * Returns a string of all active inputs in the table.
	 *
	 * @return a string listing all key and value pairs
	 */
	public String toString() {
		StringBuilder s = new StringBuilder();
		for(int i = 0; i < storage.length; i++) {
			if(storage[i] != null && !isTombstone(i)) {
				s.append(storage[i] + "\n");
			}
		}
		return s.toString().trim();
	}
	
	/**
	 * Returns a string of the table with tombstone positions.
	 *
	 * @return a debug string
	 */
	public String toStringDebug() {
		StringBuilder s = new StringBuilder();
		for(int i = 0; i < storage.length; i++) {
			if(!isTombstone(i)) {
				s.append("[" + i + "]: " + storage[i] + "\n");
			}
			else {
				s.append("[" + i + "]: tombstone\n");
			}
			
		}
		return s.toString().trim();
	}
	
	//-------------------------------------------------------------
	// END OF PROVIDED METHODS SECTION 
	//-------------------------------------------------------------
}

	//-------------------------------------------------------------
	// TESTING CODE   
	//-------------------------------------------------------------
	/*
	public void main(String[] args) {
		//main method for testing, edit as much as you want
		HashTable<String,Integer> ht1 = new HashTable<>(10);
		HashTable<Integer,Character> ht2 = new HashTable<>(5);
		
		//initialize
		if(ht1.getCapacity() == 10 && ht2.getCapacity() == 5 && ht1.size() == 0 && ht2.size() == 0) {
			System.out.println("Yay 1");
		}
		
		//put
		ht1.put("a",1); //"a".hashCode = 97
		ht1.put("b",1); //"b".hashCode = 98
		ht1.put("b",2); //update
		ht1.put("b",3);
		
		//System.out.println(ht1);
		//System.out.println(ht1.toStringDebug());
		
		if(ht1.toString().equals("a:1\nb:3") 
			&& ht1.toStringDebug().equals("[0]: null\n[1]: null\n[2]: null\n[3]: null\n[4]: null\n[5]: null\n[6]: null\n[7]: a:1\n[8]: b:3\n[9]: null")) {
			System.out.println("Yay 2");
		}
		
		
		if(!ht1.put(null,0) && ht1.getCapacity() == 10 && ht1.size() == 2 && ht1.get("a")==1 && ht1.get("b")==3) {
			System.out.println("Yay 3");
		}
		
		//put with collision
		ht2.put(12,'A');
		ht2.put(22,'B');
		ht2.put(37,'C');
		//System.out.println(ht2.toStringDebug());
		ht2.put(47,'D');

		//System.out.println(ht2);
		//System.out.println(ht2.toStringDebug());
		
		if(ht2.getCapacity() == 10 && ht2.size() == 4 && ht2.get(1)==null 
			&& ht2.get(12)=='A' && ht2.get(22)=='B' && ht2.get(37)=='C'
			&& ht2.get(47)=='D') {
			System.out.println("Yay 4");
		}

		if(ht2.toString().equals("12:A\n22:B\n47:D\n37:C") && 
			ht2.toStringDebug().equals("[0]: null\n[1]: null\n[2]: 12:A\n[3]: 22:B\n[4]: null\n[5]: null\n[6]: null\n[7]: 47:D\n[8]: 37:C\n[9]: null")) {
			System.out.println("Yay 5");
		}
		
		//remove
		HashTable<String,Integer> ht3 = new HashTable<>(2);
		ht3.put("apple",1);  //hashCode: 93029210

		if(ht3.remove("apple") == 1 && ht3.remove("banana") == null && ht3.toString().equals("") 
			&& ht3.toStringDebug().equals("[0]: tombstone\n[1]: null")) {
			ht3.put("B",1);
			if(ht3.toString().equals("B:1") && ht3.toStringDebug().equals("[0]: B:1\n[1]: null")) {
				System.out.println("Yay 6");
			}
		}
		
		//rehash
		if(!ht2.rehash(2) && ht2.size() == 4 && ht2.getCapacity() == 10) {
			System.out.println("Yay 7");
		}
		
		if(ht2.rehash(7) && ht2.size() == 4 && ht2.getCapacity() == 7) {
			System.out.println("Yay 8");
		}
		//System.out.println(ht2);
		//System.out.println(ht2.toStringDebug());
		
		if(ht2.toString().equals("22:B\n37:C\n12:A\n47:D") 
			&& ht2.toStringDebug().equals("[0]: null\n[1]: 22:B\n[2]: 37:C\n[3]: null\n[4]: null\n[5]: 12:A\n[6]: 47:D")) {
			System.out.println("Yay 9");
		}
		
	}*/
	
