Iterator<String> iterator = list.iterator();

while(iterator.hasNext())
    System.out.println(iterator.next());

for(iterator = list.iterator(); iterator.hasNext();)
    System.out.println(iterator.next());

for(String element : list)
    System.out.println(element);

String elements[]={"A","B","C","D"};

List list=new ArrayList(Arrays.asList(elements));

System.out.println(list);
/*trimToSIze
reduce the capapcity of arraylist to the current size*/
ArrayList list = new ArrayList();
list.add("A");
list.ensureCapacity(10);
list.trimToSize();
ArrayList<Boolean> list = new ArrayList<>();

list.add(true);

boolean flag = list.get(0);
List list = Arrays.asList("A","B","C","D");

Iterator iter = list.iterator();

while(iter.hasNext())
    System.out.println(iter.next());