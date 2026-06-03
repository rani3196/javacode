package basics.programs;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class DuplicateCharacters 
{
	public static void main(String[] args) 
	{
		String str="programming";
		
		HashMap<Character,Integer> map= new HashMap<Character,Integer>();
		
		for(int i=0; i <str.length(); i++)
		{
			char ch=str.charAt(i);
			if(map.containsKey(ch))
			{
				map.put(ch, map.get(ch)+1);
			}
			else
			{
				map.put(ch, 1);
			}
		}
		Set<Entry<Character,Integer>> s=	map.entrySet();
		
		for(Entry<Character,Integer> value : s)
		{
			if(value.getKey() > 1)
			{
				System.out.println(value.getKey() + " : "+value.getValue());
			}
		}
		
	}
}