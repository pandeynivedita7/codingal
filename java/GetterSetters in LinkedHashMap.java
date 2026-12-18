/*linkedHAshMap getter and setter*/
LinkedHashMap<String,String> lHashMap = new LinkedHashMap<>();

lHashMap.put("1","One");
lHashMap.put("2","Two");// insert key-values
lHashMap.put("3","Three");// insert key-values

Set st = lHashMap.keySet();// get all keys from linkedHashMap

Iterator itr = st.iterator();// get iterator from set key

while(itr.hasNext())// check if iterator has next element
    System.out.println(itr.next());// print all keys from linkedHashMap 1 2 3

st.remove("2");// remove key from linkedHashMap

boolean blnExists = lHashMap.containsKey("2");//False because key 2 is removed from linkedHashMap
System.out.println(blnExists);
Collection c = lHashMap.values();// get all values from linkedHashMap
Iterator itr = c.iterator();// create iterator for collection

while(itr.hasNext())// iterate through the collection
    System.out.println(itr.next());

    boolean blnExists = lHashMap.containsKey("3");
System.out.println(blnExists);

lHashMap.clear();

System.out.println(lHashMap.size());

Object obj = lHashMap.remove("2");

System.out.println(obj + " was Removed");




