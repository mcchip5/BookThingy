import java.io.*;
import java.util.*;
import java.util.concurrent.*;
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


			readFileWithThread(filename1, outfilename1);
			readFileWithThread(filename2, outfilename2);
			long endTimeThread = System.currentTimeMillis();
			long totalTimeThread = endTime - startTime;

			System.out.println("Took " + totalTimeThread + "ms");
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

		public void readFileWithThread(String inFile, String outFile){
			ExecutorService execute = Executors.newFixedThreadPool(10);
			List<Future<String>> future = new ArrayList<>();
			try(BufferedReader br = new BufferedReader(new FileReader(inFile))){
				String line = "";
				while((line = br.readLine()) != null){
					String currentLine = line;
					Callable<String> task = () -> {
						String outLine = "";

						String[] tokens = currentLine.split(" ");
						for (String token : tokens){
							for (int x = 0; x < token.length(); x++){
								outLine = token.charAt(x) + outLine;
							}
						}
						return outLine;
					};
					future.add(execute.submit(task));
				}

			}catch(IOException e){
				e.printStackTrace();
			}

			execute.shutdown();

			try(BufferedWriter bw = new BufferedWriter(new FileWriter(outFile))){
				for(Future<String> f : future){
					String processed = f.get();
					bw.write(processed);
					bw.newLine();
				}
			}catch(Exception e){
				e.printStackTrace();
			}
		}

		public static void main(String[] args){
			bookthingy app = new bookthingy();
		}
	}