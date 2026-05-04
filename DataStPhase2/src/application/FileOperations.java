package application;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileOperations {

	public static List<String> readFile(String path) {
		List<String> list = new ArrayList<>();
		try {
			Scanner in = new Scanner(new FileInputStream(new File(path)));
			while ( in.hasNext() ) {
				String line = in.nextLine();
				line = line.trim();
				line = line.replaceAll("<[ ]*" , "<").replaceAll("[ ]*>" , ">\n").replaceAll("</[ ]*" , "\n</");
				String[] newLines = line.split("\n");
				for ( String ele : newLines ) {
					if ( !ele.isEmpty() ) {
						list.add(ele);
					}
				}
			}
		} catch ( FileNotFoundException ex ) {
		}
		return list;
	}

	public static boolean isValidFileData(List<String> list) {
		if ( list.get(0).equals("<242>") && list.get(list.size() - 1).equals("</242>") ) {
			CursorStack<String> stack = new CursorStack<>();
			for ( String tag : list ) {
				switch ( tag ) {
				case "<242>":
				case "<section>":
				case "<infix>":
				case "<postfix>":
				case "<equation>":
					stack.push(tag);
					break;
				case "</242>":
				case "</section>":
				case "</infix>":
				case "</postfix>":
				case "</equation>":
					if ( stack.isEmpty() ) {
						return false;
					}
					String openTag = stack.pop();
					String tagName = tag.substring(2 , tag.length() - 1).trim();
					String openTagName = openTag.substring(1 , openTag.length() - 1).trim();
					if ( !tagName.equals(openTagName) ) {
						return false;
					}
				}
			}
			return true;
		}
		return false;
	}

	public static List<Section> getSections(List<String> list) {
		List<Section> sections = new ArrayList<>();
		for ( int i = 0 ; i < list.size() ; ) {
			if ( list.get(i++).equals("<section>") ) {
				Section newSection = new Section();
				while ( !list.get(i).equals("</section>") ) {
					String fix = list.get(i++);
					if ( fix.equals("<infix>") ) {
						Infix newInfix = new Infix();
						while ( !list.get(i).equals("</infix>") ) {
							if ( list.get(i++).equals("<equation>") ) {
								Equation newEquation = new Equation(list.get(i++) , Equation.IN2POST);
								newInfix.addEquation(newEquation);
							}
						}
						newSection.setInfix(newInfix);
					} else if ( fix.equals("<postfix>") ) {
						Postfix newPostfix = new Postfix();
						while ( !list.get(i).equals("</postfix>") ) {
							if ( list.get(i++).equals("<equation>") ) {
								Equation newEquation = new Equation(list.get(i++) , Equation.POST2PRE);
								newPostfix.addEquation(newEquation);
							}
						}
						newSection.setPostfix(newPostfix);
					}
				}
				sections.add(newSection);
			}
		}
		return sections;

	}

}