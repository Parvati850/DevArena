MERGE INTO levels (id, name, description, required_xp, order_index) KEY(id) VALUES
(1, 'Gurukul of Logic', 'Hone your critical thinking skills.', 0, 1),
(2, 'Nalanda Labyrinth', 'Navigate complex data structures.', 100, 2),
(3, 'Streams of Saraswati', 'Master the flow of information.', 300, 3),
(4, 'NullX Citadel', 'The final challenge.', 500, 4);

MERGE INTO puzzles (id, level_id, title, description, puzzle_type, expected_answer, reward_xp) KEY(id) VALUES
(1, 1, 'The NullPointerException', 'You encounter a mysterious artifact that crashes upon touch. How do you safely check if a String variable `ancientScroll` has text before invoking `.length()`? Enter the missing condition.', 'LOGIC', 'ancientScroll != null', 100),
(5, 1, 'The Infinite Loop', 'A rogue process is spinning endlessly. Which loop type guarantees execution at least once regardless of the condition?', 'LOGIC', 'do-while', 100),
(6, 1, 'The Missing Break', 'In a switch statement, what keyword prevents execution from falling through to the next case?', 'LOGIC', 'break', 100),
(2, 2, 'The Lost Map', 'The ancient monks stored their sacred keys in a collection that ensures NO duplicates, but does not maintain insertion order. Which interface did they use?', 'KNOWLEDGE', 'Set', 100),
(7, 2, 'The Ordered Scroll', 'Which List implementation provides fast random access but is slower for insertions and deletions in the middle?', 'KNOWLEDGE', 'ArrayList', 100),
(8, 2, 'The Key-Value Vault', 'Which interface maps keys to values, prohibiting duplicate keys?', 'KNOWLEDGE', 'Map', 100),
(3, 3, 'The Flow of Data', 'You are presented with a river of data (a List of Strings). You need to transform each string to uppercase and collect them into a new List using the Streams API. Which terminal operation do you use after `.map(String::toUpperCase)`?', 'STREAMS', '.toList()', 100),
(9, 3, 'The Filtered Stream', 'Which intermediate stream operation removes elements that do not match a given Predicate?', 'STREAMS', 'filter', 100),
(10, 3, 'The Single Source', 'Which stream method returns an Optional describing some element of the stream, or an empty Optional if the stream is empty?', 'STREAMS', 'findAny()', 100),
(4, 4, 'Final Strike', 'To defeat NullX, you must invoke the Singleton Pattern correctly. Which keyword prevents a class from being inherited, often used in Singleton design?', 'PATTERN', 'final', 300),
(11, 4, 'Encapsulation Shield', 'NullX attempts to mutate your internal state directly. What access modifier should you apply to variables to hide them from other classes?', 'PATTERN', 'private', 300),
(12, 4, 'Polymorphic Attack', 'NullX throws multiple types of exceptions. Which block must be placed at the very end of a try-catch chain to guarantee execution regardless of success or failure?', 'PATTERN', 'finally', 300);

MERGE INTO achievements (id, type, name, description, icon_path, reward_xp) KEY(id) VALUES
(1, 'FIRST_STEP', 'First Step', 'You entered the realm.', 'bi-star-fill', 50),
(2, 'LOGIC_MASTER', 'Logic Master', 'Mastered the flow.', 'bi-check-circle', 100),
(3, 'EXPLORER', 'Explorer', 'Reached a new level.', 'bi-compass', 100),
(4, 'WISDOM_SEEKER', 'Wisdom Seeker', 'Accumulated 500 XP.', 'bi-lightbulb', 50),
(5, 'NEVER_GIVE_UP', 'Persistent Soul', 'Failed but tried again.', 'bi-heart', 20);

MERGE INTO quotes (id, category, text, author) KEY(id) VALUES
(1, 'ENCOURAGEMENT', 'First, solve the problem. Then, write the code.', 'John Johnson'),
(2, 'PERSISTENCE', 'Any fool can write code that a computer can understand. Good programmers write code that humans can understand.', 'Martin Fowler'),
(3, 'CRITICAL_THINKING', 'Code is like humor. When you have to explain it, it is bad.', 'Cory House');

MERGE INTO boss_battles (id, level_id, boss_name, max_health, puzzle_id) KEY(id) VALUES
(1, 4, 'NullX', 9999, 4);
