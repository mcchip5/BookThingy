public class bookthingy{

		public bookthingy(){
			String filename1 = "christmas carol.txt"
			String filename2 = "a modest proposal.txt"
			String outfilename1 = "christmas carol output.txt"
			String outfilename2 = "a modest proposal output.txt"
		}

		public void readFile(String inFile, String outFile){
			try(
				BufferedReader br = new BufferedReader(new FileReader(inFile));
				BufferedWriter bw = new BufferedWriter(new FileWriter(outFile));)
				{
				String line = "";
				while((line == br.readLine()) != null){




					bw.write(line);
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