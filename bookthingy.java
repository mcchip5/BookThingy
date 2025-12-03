import java.io.*;
public class bookthingy{

		public bookthingy(){

			long startTime = System.currentTimeMillis();
			String filename1 = "christmas carol.txt";
			String filename2 = "a modest proposal.txt";
			String outfilename1 = "christmas carol output.txt";
			String outfilename2 = "a modest proposal output.txt";

			readFile(filename1, outfilename1);
			readFile(filename2, outfilename2);
			long endTime = System.currentTimeMillis();
			long totalTime = endTime - startTime;

			System.out.println("Took " + totalTime + "ms");
		}

		public void readFile(String inFile, String outFile){
			try(
				BufferedReader br = new BufferedReader(new FileReader(inFile));
				BufferedWriter bw = new BufferedWriter(new FileWriter(outFile));)
				{
				String line = "";
				while((line = br.readLine()) != null){
					String outLine = "";

					String[] tokens = line.split(" ");
					for (String token : tokens){
						for (int x = 0; x < token.length(); x++){
							outLine = token.charAt(x) + outLine;
						}

					}
					bw.write(outLine);
					bw.newLine();
				}
			}
			catch(IOException e){
				e.printStackTrace();
			}
		}

		public static void main(String[] args){
			bookthingy app = new bookthingy();
		}
	}