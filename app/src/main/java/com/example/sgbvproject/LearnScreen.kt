package com.example.sgbvproject

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class Article(
    val title: String,
    val description: String,
    val category: String,
    val readTime: String,
    val color: Color,
    val content: String
)

@Composable
fun LearnScreen(navController: NavController) {
    val orange = Color(0xFFF97316)
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All Topics") }
    var selectedArticle by remember { mutableStateOf<Article?>(null) }

    val categories = listOf("All Topics", "Know Your Rights", "Prevention", "Survivor Support", "Bystander Tips", "Legal Resources", "Mental Health", "Safety Planning")

    val articles = listOf(
        Article("Safety Planning: A Step-by-Step Guide",
            "Create a personalised safety plan to protect yourself and your loved ones, whether planning to leave or staying in a difficult situation.",
            "Safety Planning", "7 min", Color(0xFF7C3AED),
            """A safety plan is a personalised, practical plan that includes ways to remain safe while in an abusive relationship, planning to leave, or after you leave.

STEP 1 — IDENTIFY TRUSTED PEOPLE
Think of at least 3 people you trust who you can call in an emergency. Tell them about your situation so they can be ready to help. Store their numbers in your phone under a code name if needed.

STEP 2 — KNOW YOUR EXIT ROUTES
Identify the safest exits from your home. Practise leaving quickly. Know which doors, windows, or stairways are safest. Avoid rooms with no exits like bathrooms.

STEP 3 — PREPARE AN EMERGENCY BAG
Keep a bag ready with: ID documents, birth certificates, some cash, a change of clothes, phone charger, and any medications. Store it somewhere accessible, or leave it with a trusted person.

STEP 4 — ESTABLISH A CODE WORD
Create a code word with trusted friends or family that signals you need help without alerting the abuser.

STEP 5 — KNOW YOUR LOCAL RESOURCES
Know the location of your nearest police station, hospital, and shelter. Keep emergency numbers saved: Police 999, GVRC 0800 720 900, Nairobi Women Hospital 0900 720 150.

STEP 6 — PROTECT YOUR DIGITAL SAFETY
Clear your browser history after searching for help. Use private browsing. Consider a separate email account. Be aware of location sharing on your phone.

Remember: Your safety is the priority. A safety plan is not a sign of weakness — it is a sign of strength."""),

        Article("Kenya Constitution & SGBV Protections",
            "Learn how the Constitution of Kenya 2010 protects survivors of SGBV under Articles 29, 45, and the Sexual Offences Act 2006.",
            "Legal Resources", "5 min", Color(0xFF059669),
            """Kenya has a strong legal framework protecting survivors of sexual and gender-based violence.

CONSTITUTION OF KENYA 2010
Article 29 — Freedom and Security of the Person: Every person has the right to freedom and security, including the right not to be subjected to any form of violence, torture, or cruel treatment.

Article 45 — Family: The state shall enact legislation that recognises and protects the family, and protects the rights of all family members including women and children.

THE SEXUAL OFFENCES ACT 2006
This is Kenya's primary law addressing sexual violence. Key provisions include:
- Definition and criminalisation of rape, defilement, and sexual assault
- Minimum sentences of 10 years for rape and 15 years for defilement
- Protection of victims' identities during trials
- Establishment of a Sex Offenders Register
- Provisions for medical examination of survivors

THE PROTECTION AGAINST DOMESTIC VIOLENCE ACT 2015
This act provides protection for victims of domestic violence including:
- Protection orders obtainable from magistrate courts
- Prohibition of economic abuse, emotional abuse, and harassment
- Recognition of marital rape as an offence

YOUR RIGHTS AS A SURVIVOR
- Right to medical treatment without requiring a police report first
- Right to a P3 form (medical examination form) from any public hospital for free
- Right to report to the Gender Desk at any police station
- Right to legal representation and a fair hearing"""),

        Article("Healing from Trauma: A Journey, Not a Destination",
            "Understanding trauma responses and exploring pathways to healing after experiencing violence.",
            "Mental Health", "6 min", Color(0xFFEC4899),
            """Healing from trauma is not linear. It takes time, support, and compassion for yourself.

UNDERSTANDING TRAUMA RESPONSES
After experiencing violence, your body and mind respond in ways that are completely normal:
- Flashbacks and intrusive memories
- Difficulty sleeping or nightmares
- Feeling numb or disconnected
- Anxiety, fear, or hypervigilance
- Difficulty trusting others
These are not signs of weakness — they are natural responses to abnormal events.

THE STAGES OF HEALING
Stage 1 — Safety and Stabilisation: Focus on feeling safe in your body and environment. This may involve finding safe housing, building a support network, and learning grounding techniques.

Stage 2 — Processing: Working through the traumatic memories, ideally with a trained counsellor. You do not have to do this alone.

Stage 3 — Integration: Rebuilding your life and sense of self. Many survivors find new meaning, strength, and purpose through their healing journey.

PRACTICAL STEPS YOU CAN TAKE TODAY
- Talk to someone you trust
- Contact a counsellor (Oasis Africa: 020 2690512, Faraja Centre: 020 2673497)
- Practice grounding: name 5 things you can see, 4 you can touch, 3 you can hear
- Be gentle with yourself — healing takes time

REMEMBER
You are not defined by what happened to you. Seeking help is a sign of courage."""),

        Article("Bystander Intervention: Safe Ways to Help",
            "Learn the 5 Ds of bystander intervention and how you can safely step in when you witness harassment or violence.",
            "Bystander Tips", "4 min", Color(0xFF3B82F6),
            """Bystander intervention means safely stepping in when you witness harassment or violence. You do not have to be a hero — small actions can make a big difference.

THE 5 Ds OF BYSTANDER INTERVENTION

1. DIRECT
Directly address the situation if it is safe to do so. Calmly say "That is not okay" or "Leave them alone." Only do this if you feel safe.

2. DISTRACT
Create a distraction to interrupt the situation without confronting anyone. Spill something, ask for directions, start a conversation with the person being targeted.

3. DELEGATE
Get help from someone in authority — a security guard, teacher, manager, or police officer. You do not have to handle it alone.

4. DELAY
If you cannot act in the moment, check in with the person afterwards. "Are you okay? I saw what happened. Can I help you?" This still matters.

5. DOCUMENT
Record what is happening if it is safe to do so, but do not put yourself in danger. Ask the survivor if they want a copy before sharing anything.

IMPORTANT SAFETY NOTES
- Never put yourself in physical danger
- Do not escalate a situation
- Focus on helping the person targeted, not arguing with the perpetrator
- Always ask the survivor what help they want"""),

        Article("How to Support a Survivor",
            "Learn how to be a supportive ally to someone who has experienced SGBV, including what to say, what to avoid, and how to help.",
            "Survivor Support", "4 min", Color(0xFF10B981),
            """If someone you care about discloses that they have experienced SGBV, your response in that moment matters enormously.

WHAT TO SAY
✓ "I believe you."
✓ "This is not your fault."
✓ "Thank you for trusting me."
✓ "I am here for you."
✓ "What do you need right now?"

WHAT NOT TO SAY
✗ "Why didn't you leave sooner?"
✗ "What were you wearing?"
✗ "Are you sure that's what happened?"
✗ "Have you tried talking to him/her?"
✗ "Think about the children / the family."

HOW TO PRACTICALLY HELP
- Listen without judgement — sometimes people just need to be heard
- Let them make their own decisions — do not pressure them to report or leave
- Help them access resources if they want (GVRC, shelters, legal aid)
- Check in regularly without being intrusive
- Take care of yourself too — supporting survivors can be emotionally heavy

RESPECTING THEIR AUTONOMY
The most important thing is to let the survivor lead. Do not make decisions for them. Trust that they know their situation best."""),

        Article("Recognising Warning Signs of Abuse",
            "Learn to identify the early warning signs of abusive behaviour in relationships to protect yourself and others.",
            "Prevention", "6 min", Color(0xFFF59E0B),
            """Abuse rarely starts with physical violence. It often begins with subtle controlling behaviours that gradually escalate.

EARLY WARNING SIGNS
- Extreme jealousy or possessiveness disguised as love
- Constant checking — calling or texting to know where you are at all times
- Isolating you from friends and family
- Criticising or humiliating you, especially in public
- Making all the decisions in the relationship
- Controlling finances or preventing you from working

EMOTIONAL AND PSYCHOLOGICAL ABUSE
- Constant criticism and put-downs
- Gaslighting — making you question your own memory or sanity
- Threatening to hurt themselves if you leave
- Using children as leverage
- Public humiliation

ESCALATION SIGNS
- Destroying property during arguments
- Blocking exits during arguments
- Threatening violence
- Any physical contact during conflict — grabbing, pushing, or blocking

HEALTHY RELATIONSHIP SIGNS
A healthy relationship includes:
✓ Mutual respect and trust
✓ Open and honest communication
✓ Support for each other's independence
✓ Shared decision-making
✓ Feeling safe to express yourself

WHAT TO DO
If you recognise these signs, talk to someone you trust or contact a helpline. You deserve to be safe and respected."""),

        Article("Understanding Your Rights as a Survivor",
            "Learn about the legal protections and rights available to survivors of SGBV, including protection orders and workplace accommodations.",
            "Know Your Rights", "5 min", Color(0xFF7C3AED),
            """As a survivor of SGBV in Kenya, you have specific legal rights that protect you.

YOUR RIGHT TO REPORT
- You can report to any police station in Kenya
- Ask specifically for the Gender Desk
- You have the right to a female officer if you prefer
- You can report even if time has passed since the incident

YOUR RIGHT TO MEDICAL CARE
- Any public hospital must treat you without requiring a police report first
- You are entitled to a free P3 form for documentation of injuries
- Post-exposure prophylaxis (PEP) for HIV must be given within 72 hours
- Emergency contraception is available at public hospitals

PROTECTION ORDERS
Under the Protection Against Domestic Violence Act 2015:
- You can apply for a protection order at your nearest magistrate court
- Temporary protection orders can be granted the same day
- Violation of a protection order is a criminal offence

WORKPLACE RIGHTS
- You have the right not to be discriminated against as a survivor
- You may be entitled to leave for medical and legal appointments
- Speak to HR or a legal aid organisation for specific advice

FREE LEGAL AID
- FIDA Kenya: 020 2712694
- Federation of Women Lawyers: 020 3875346
- Legal Aid Centre of Eldoret (for Western Kenya)"""),

        Article("The Sexual Offences Act Kenya 2006",
            "A comprehensive overview of Kenya's Sexual Offences Act, penalties, reporting procedures and victim rights under Kenyan law.",
            "Legal Resources", "8 min", Color(0xFF059669),
            """The Sexual Offences Act (SOA) 2006 is Kenya's main law addressing sexual violence.

KEY DEFINITIONS
Rape (Section 3): Intentional and unlawful sexual penetration of a person without their consent. Minimum sentence: 10 years imprisonment.

Defilement (Section 8): Sexual penetration of a child under 18. Minimum sentence: 15 years; life imprisonment if victim is under 11.

Sexual Assault (Section 5): Unlawful sexual contact without penetration. Minimum sentence: 10 years.

Gang Rape (Section 10): Sexual offence committed by more than one person. Minimum sentence: 15 years.

CONSENT
The Act clearly defines consent as free and voluntary agreement. Consent cannot be given by a person who is: intoxicated, asleep, under 18, or under threats or force.

REPORTING PROCESS
1. Go to the nearest police station or Gender Desk
2. Request a P3 form from a public hospital
3. Medical examination should be done within 72 hours
4. Statement is taken by police
5. Case is forwarded to the Director of Public Prosecutions

VICTIM PROTECTIONS UNDER THE ACT
- Identity of victim cannot be published
- In-camera (private) hearings available on request
- Victim can have a support person present
- Cross-examination on sexual history is restricted

SEX OFFENDERS REGISTER
Convicted sex offenders are registered and restrictions placed on their contact with children and vulnerable persons."""),

        Article("Mental Health After SGBV: Kenyan Resources",
            "Discover mental health support services available in Kenya including GVRC, Oasis Africa and Befrienders Kenya.",
            "Mental Health", "4 min", Color(0xFFEC4899),
            """Getting mental health support after experiencing SGBV is important and available in Kenya.

COUNSELLING SERVICES IN KENYA

GVRC — Gender Violence Recovery Centre
Location: Nairobi Women Hospital, Hurlingham
Phone: 0800 720 900 (toll-free, 24/7)
Services: Trauma counselling, medical care, legal support

Oasis Africa
Location: Nairobi
Phone: 020 2690512
Services: Trauma counselling, community healing programmes

Faraja Counselling Centre
Location: Nairobi
Phone: 020 2673497
Services: Individual and group counselling, affordable rates

Befrienders Kenya
Phone: 0800 723 253 (24/7 helpline)
Services: Emotional support, crisis counselling

WHAT TO EXPECT FROM COUNSELLING
- A safe, confidential space to talk
- No pressure to share more than you are ready to
- Support in processing your experience
- Practical coping strategies
- Help connecting to other services if needed

SELF-CARE WHILE HEALING
- Maintain a routine where possible
- Stay connected with trusted people
- Get enough sleep and eat regularly
- Limit alcohol and substances
- Be patient and kind with yourself

You do not have to go through this alone. Help is available.""")
    )

    // If an article is selected, show the detail view
    if (selectedArticle != null) {
        val article = selectedArticle!!
        Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF9FAFB))) {
            Box(modifier = Modifier.fillMaxWidth().background(article.color).padding(16.dp)) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { selectedArticle = null }) {
                            Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(article.category, color = Color.White.copy(alpha = 0.8f), fontSize = 11.sp)
                            Text(article.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Spacer(modifier = Modifier.width(48.dp))
                        Icon(Icons.Filled.Person, contentDescription = null, tint = Color.White.copy(alpha = 0.7f), modifier = Modifier.size(12.dp))
                        Text(" Admin", color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.Filled.Timer, contentDescription = null, tint = Color.White.copy(alpha = 0.7f), modifier = Modifier.size(12.dp))
                        Text(" ${article.readTime} read", color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp)
                    }
                }
            }
            Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
                Text(article.content, fontSize = 14.sp, lineHeight = 22.sp, color = Color(0xFF1F2937))
                Spacer(modifier = Modifier.height(32.dp))
                Button(
                    onClick = { selectedArticle = null },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = article.color),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Back to Articles")
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
        return
    }

    val filtered = articles.filter {
        (selectedCategory == "All Topics" || it.category == selectedCategory) &&
        (searchQuery.isEmpty() || it.title.contains(searchQuery, ignoreCase = true))
    }
    val featured = articles.take(3)

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF9FAFB))) {
        Column(modifier = Modifier.fillMaxWidth().background(orange).padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(32.dp).clip(RoundedCornerShape(8.dp)).background(Color.White.copy(alpha = 0.2f)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Filled.MenuBook, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text("Learn & Educate", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("Knowledge is power", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = searchQuery, onValueChange = { searchQuery = it },
                placeholder = { Text("Search articles...", color = Color.White.copy(alpha = 0.7f)) },
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.White.copy(alpha = 0.5f), focusedBorderColor = Color.White,
                    unfocusedTextColor = Color.White, focusedTextColor = Color.White
                ),
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = Color.White) }
            )
        }

        Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
            if (searchQuery.isEmpty() && selectedCategory == "All Topics") {
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Star, contentDescription = null, tint = orange, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Featured", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    featured.forEach { article ->
                        Card(
                            modifier = Modifier.width(160.dp).clickable { selectedArticle = article },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(2.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Box(modifier = Modifier.size(36.dp).clip(RoundedCornerShape(8.dp)).background(article.color.copy(alpha = 0.15f)), contentAlignment = Alignment.Center) {
                                    Icon(Icons.Filled.Article, contentDescription = null, tint = article.color, modifier = Modifier.size(18.dp))
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(article.title, fontWeight = FontWeight.SemiBold, fontSize = 12.sp, maxLines = 2)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(article.description, fontSize = 10.sp, color = Color.Gray, maxLines = 3)
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Person, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(10.dp))
                                    Text(" Admin", fontSize = 9.sp, color = Color.Gray)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(Icons.Filled.Timer, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(10.dp))
                                    Text(" ${article.readTime}", fontSize = 9.sp, color = Color.Gray)
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            Row(modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                categories.forEach { cat ->
                    FilterChip(selected = selectedCategory == cat, onClick = { selectedCategory = cat },
                        label = { Text(cat, fontSize = 11.sp) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = orange, selectedLabelColor = Color.White))
                }
            }
            Spacer(modifier = Modifier.height(8.dp))

            // ✅ ARTICLES ARE NOW CLICKABLE — opens full content
            filtered.forEach { article ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp).clickable { selectedArticle = article },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(article.color.copy(alpha = 0.15f)), contentAlignment = Alignment.Center) {
                            Icon(Icons.Filled.Article, contentDescription = null, tint = article.color, modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(article.title, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(article.description, fontSize = 11.sp, color = Color.Gray, maxLines = 2)
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Box(modifier = Modifier.background(article.color.copy(alpha = 0.15f), RoundedCornerShape(4.dp)).padding(horizontal = 6.dp, vertical = 2.dp)) {
                                    Text(article.category, fontSize = 9.sp, color = article.color, fontWeight = FontWeight.Medium)
                                }
                                Icon(Icons.Filled.Person, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(10.dp))
                                Text("Admin", fontSize = 10.sp, color = Color.Gray)
                                Icon(Icons.Filled.Timer, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(10.dp))
                                Text(article.readTime, fontSize = 10.sp, color = Color.Gray)
                            }
                        }
                        Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = Color.LightGray)
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
