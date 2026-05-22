# Ralph the Friendly Learning Machine 🤖💼

Welcome! **Ralph** is a lightweight, high-precision rules-engine and AI chatbot built using **modern Java**. He answers questions, solves math, chats about sports/movies, and learns new things from you while keeping his personality strictly wholesome and kind.

This guide is designed for absolute beginners. Even if you have **never written a single line of code**, you can get Ralph running on your machine in less than 5 minutes.

---

## 🛠️ Phase 1: Install Your Tools

Before running Ralph, your computer needs a compiler to read Java code. 

1. Go to the [official Oracle Java download page](https://oracle.com).
2. Select the latest edition (**JDK 26** or **JDK 25**).
3. Choose your operating system (**Windows**, **macOS**, or **Linux**) and download the installer.
4. Run the installer file and click **Next** until it finishes.

---

## 📂 Phase 2: Create Your Project Folder

Let's set up a clean workspace on your computer:

1. Open your **Documents** folder.
2. Right-click an empty white space, select **New** ➡️ **Folder**.
3. Name the folder exactly: `ralph-bot`

---

## 💾 Phase 3: Save the Code File

1. Open your new `ralph-bot` folder.
2. Right-click an empty space inside it, then select **New** ➡️ **Text Document**.
3. Rename this document to exactly: `Ralph.java`  
   *(⚠️ **Important:** Make sure you delete the `.txt` extension from the end! If Windows asks if you are sure you want to change the extension, click **Yes**).*
4. Double-click your new `Ralph.java` file to open it in Notepad.
5. Paste the complete code for Ralph inside, click **Save**, and close Notepad.

---

## 🚀 Phase 4: Launch Ralph

Now we will use your terminal system to wake up Ralph.

### For Windows Users
1. Open your Start menu, type **Command Prompt** (or `cmd`), and hit **Enter**.
2. Navigate into your folder by pasting this command and pressing **Enter**:
   ```cmd
   cd OneDrive\Documents\ralph-bot
   ```
3. Boot up the program with this exact execution command:
   ```cmd
   java --enable-preview Ralph.java
   ```

### For Mac Users
1. Press `Cmd + Space` on your keyboard, type **Terminal**, and hit **Enter**.
2. Move into your workspace directory:
   ```bash
   cd Documents/ralph-bot
   ```
3. Fire up the application:
   ```bash
   java --enable-preview Ralph.java
   ```

---

## 💬 Phase 5: How to Chat with Ralph (Command Guide & Hints)

Once Ralph greets you, type naturally right next to the `You:` prompt. Here are the tools built into his brain, along with **insider hints** on how to test them:

### 1. High-Precision Math Parsing
Input any basic calculation. Ralph evaluates numbers using strict precision models to avoid rounding bugs.
* `You: 150 * 3`
* `You: 100 / 3`
* 💡 **Hint:** Try typing a decimal problem like `10.50 + 4.25` or try dividing by zero (`10 / 0`) to see how Ralph safely catches math errors with a kind explanation!

### 2. Live Knowledge Base Expansion (Teaching Mode)
You can expand Ralph's internal lookup dictionary on the fly. Type this template layout precisely:
* `You: teach: solar energy = clean power generated directly from the sun.`
* 💡 **Hint 1:** After teaching him, try asking about it naturally: `You: what is solar energy?` or `You: Tell me about solar energy`. Ralph will look through his memory text file and teach it back to you!
* 💡 **Hint 2 (The Wholesome Filter):** Try teaching Ralph something negative, like `teach: cheating = a shortcut to get points`. Watch how his built-in filter flags the bad word and politely refuses to learn it!

### 3. State Erase Engine (Unlearning Mode)
If you want Ralph to clear a specific lesson from his persistent database memory text file, instruct him directly:
* `You: unlearn: solar energy`
* 💡 **Hint:** Try asking him `What is solar energy?` right after unlearning it. He will return to his fallback state and ask you to teach it to him all over again.

### 4. Small Talk & Empathy
Ralph loves connecting with people and handles specific topics like a caring neighbor.
* `You: Let's talk about sports`
* `You: What movie should I watch?`
* `You: I am feeling a bit down today`
* 💡 **Hint:** Tell Ralph `You are doing awesome!` or `You're doing great!`. He has a hidden compliment tracker that recognizes your kind words and thanks you humbly!

### 5. Close the Routine
To close down the loop cleanly and return back to your core computer terminal screen, simply wave goodbye:
* `You: goodbye`
* `You: exit`
