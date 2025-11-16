package com.example.quotez

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.core.content.ContextCompat
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.quotez.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    lateinit var toggle: ActionBarDrawerToggle

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHomeBinding.inflate(inflater, container, false)

        val toolbar = binding.toolAppBar
        val drawerLayout = binding.drawerLayout
        val navigationView = binding.navView

        toggle =
            ActionBarDrawerToggle(
                requireActivity(),
                drawerLayout,
                toolbar,
                R.string.open,
                R.string.close
            )

        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()
        toggle.isDrawerIndicatorEnabled = false
        toolbar.title = ""
        toolbar.setNavigationIcon(R.drawable.menu)

        toolbar.setNavigationOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.START)
        }

        toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.filter_btn -> Toast.makeText(requireContext(), "Filter", Toast.LENGTH_SHORT)
                    .show()
            }
            true
        }

        navigationView.setNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.home -> Toast.makeText(requireContext(), "Clicked Home", Toast.LENGTH_SHORT)
                    .show()

                R.id.message -> Toast.makeText(
                    requireContext(),
                    "Clicked Message",
                    Toast.LENGTH_SHORT
                ).show()

                R.id.trash -> Toast.makeText(
                    requireContext(),
                    "Clicked Trash",
                    Toast.LENGTH_SHORT
                ).show()

                R.id.setting -> Toast.makeText(
                    requireContext(),
                    "Clicked Setting",
                    Toast.LENGTH_SHORT
                ).show()

                R.id.logout -> Toast.makeText(
                    requireContext(),
                    "Clicked Logout",
                    Toast.LENGTH_SHORT
                ).show()

                R.id.share -> Toast.makeText(
                    requireContext(),
                    "Clicked Share",
                    Toast.LENGTH_SHORT
                ).show()

                R.id.feedback -> Toast.makeText(
                    requireContext(),
                    "Clicked Feedback",
                    Toast.LENGTH_SHORT
                ).show()
            }
            true
        }

        val quotesList = arrayListOf(
            QuotesModel("Success is a journey, not a destination.", "Unknown", "Success"),
            QuotesModel("दोस्त वही जो मुश्किल वक्त में पहचान में आए।", "Uzaif Mirza", "Friendship"),
            QuotesModel("Love is when the other person’s happiness is more important than your own", "Musheer Mirza", "Love"),
            QuotesModel("मेरी खामोशी को मेरी हार मत समझ, ये मेरी आदत है।", "Ali Mirza", "Attitude"),
            QuotesModel("Life is not about waiting for the storm to pass, but learning to dance in the rain", "Mubasshir Mirza", "Life"),
            QuotesModel("Success doesn’t come to you — you go to it", "Talha Mirza", "Success"),
            QuotesModel("You are my today and all of my tomorrows", "Rehan Ansari", "Love"),
            QuotesModel("وقت گزر جاتا ہے مگر اس کی سیکھ ہمیشہ رہ جاتی ہے۔", "Areeb Khan", "Life"),
            QuotesModel("दोस्ती में हिसाब नहीं दिल देखा जाता है।", "Uzaif Mirza", "Friendship"),
            QuotesModel("Good friends are blessings in disguise.", "Sufiyan Khan", "Friendship"),
            QuotesModel("Good friends are like stars. You don’t always see them, but you know they’re always there", "Samreen Fatima", "Friendship"),
            QuotesModel("तुम मिल गए हो तो लगता है सब कुछ मिल गया।", "Aslam Mirza", "Love"),
            QuotesModel("जो मुझे जैसा समझता है, वही वैसा पाता भी है।", "Avesh Pathan", "Attitude"),
            QuotesModel("Prove yourself to yourself, not others", "Unknown", "Attitude"),
            QuotesModel("जहाँ दोस्ती सच्ची होती है, वहाँ फ़ासले मायने नहीं रखते।", "Samreen Fatima", "Friendship"),
            QuotesModel("Silent people have the loudest minds", "Stephen Hawking", "Attitude"),
            QuotesModel("Every moment is a fresh beginning.", "Ali Mirza", "Life"),
            QuotesModel("Success is not final, failure is not fatal: it is the courage to continue that counts", "Winston Churchill", "Success"),
            QuotesModel("Life is what happens when you’re busy making other plans", "John Lennon", "Life"),
            QuotesModel("Work hard in silence, let success make the noise.", "Rehan Ansari", "Success"),
            QuotesModel("دوست وہ نہیں جو فائدہ دیکھے، دوست وہ ہے جو ساتھ کھڑا رہے۔", "Areeb Khan", "Friendship"),
            QuotesModel("Love grows when two hearts trust each other.", "Unknown", "Love"),
            QuotesModel("I don’t have an attitude problem, you have a perception problem", "Sufiyan Khan", "Attitude"),
            QuotesModel("I fell in love with you because you loved me when I couldn’t love myself", "Sameer Mirza", "Love"),
            QuotesModel("Life becomes easier when you learn to accept what you cannot change.", "Unknown", "Life"),
            QuotesModel("दोस्ती में हिसाब नहीं दिल देखा जाता है।", "Uzaif Mirza", "Friendship"),
            QuotesModel("محبت میں جیت اسی کی ہوتی ہے جو دل سے ہار جائے۔", "Ayaan Sheikh", "Love"),
            QuotesModel("Life is short. Smile while you still have teeth", "Aqdash Mirza", "Life"),
            QuotesModel("The purpose of our lives is to be happy", "Dalai Lama", "Life"),
            QuotesModel("محبت وہ نہیں جو دوسروں کو دکھائی جائے، محبت وہ ہے جو دل میں بسائی جائے۔", "Ayaan Sheikh", "Love"),
            QuotesModel("میں چپ رہتا ہوں اسکا مطلب یہ نہیں کہ مجھے بولنا نہیں آتا۔", "Faiez Rehman", "Attitude"),
            QuotesModel("Friends are the family we choose for ourselves", "Uzaif Mirza", "Friendship"),
            QuotesModel("A real friend is one who walks in when the rest of the world walks out", "Amaan Siddiqui", "Friendship"),
            QuotesModel("True love doesn’t need proof, the eyes always reveal it", "Hamdaan Mirza", "Love"),
            QuotesModel("I don’t have an attitude problem, you just can’t handle my personality.", "Faiez Rehman", "Attitude"),
            QuotesModel("Success is walking from failure to failure with no loss of enthusiasm", "Afzal Mirza", "Success"),
            QuotesModel("بہترین دوست وہ ہے جو آپ کے دل کی آواز بن جائے۔", "Talha Mirza", "Friendship"),
            QuotesModel("Be yourself; the world will adjust.", "Afzal Mirza", "Attitude"),
            QuotesModel("Do not let the behavior of others destroy your inner peace", "Dalai Lama", "Life"),
            QuotesModel("I am not special, I am just a limited edition", "Unknown", "Attitude"),
            QuotesModel("Success doesn’t come from what you do occasionally, it comes from what you do consistently", "Marie Forleo", "Success"),
            QuotesModel("Where there is love, there is life", "Mahatma Gandhi", "Love"),
            QuotesModel("मैं चुप रहता हूँ इसका मतलब ये नहीं कि मुझे बोलना नहीं आता।", "Faiez Rehman", "Attitude"),
            QuotesModel("ज़िंदगी वही है जो हर रोज़ नई सीख दे जाए।", "Mubasshir Mirza", "Life"),
            QuotesModel("Time changes everything except something within us which is always surprised by change.", "Unknown", "Life"),
            QuotesModel("Friendship doubles the joy and divides the sorrow", "Ibrahim Shaikh", "Friendship"),
            QuotesModel("محنت کبھی ضائع نہیں جاتی، وقت ضرور لگتا ہے۔", "Faisal Khan", "Success"),
            QuotesModel("Dream big, stay positive, work hard, and enjoy the journey", "Umar Malik", "Success"),
            QuotesModel("زندگی کو مسکراہٹ کے ساتھ جیو، شکایت کے ساتھ نہیں۔", "Amaan Siddiqui", "Life"),
            QuotesModel("मेहनत करने वालों की कभी हार नहीं होती।", "Talha Mirza", "Success"),
            QuotesModel("Don’t stop when you’re tired. Stop when you’re done", "Unknown", "Success"),
            QuotesModel("Success doesn’t come to you — you go to it", "Talha Mirza", "Success"),
            QuotesModel("A real friend is one who walks in when the rest of the world walks out", "Walter Winchell", "Friendship"),
            QuotesModel("سچا دوست وہ ہے جو آپ کو سچ بتائے، چاہے وہ کڑوا ہی کیوں نہ ہو۔", "Amir Qureshi", "Friendship"),
            QuotesModel("Life is not about waiting for the storm to pass but learning to dance in the rain", "Vivian Greene", "Life"),
            QuotesModel("Every love story is beautiful, but ours is my favorite", "Aslam Mirza", "Love"),
            QuotesModel("तुम्हारे बिना हर खुशी अधूरी लगती है।", "Hiba Khan", "Love"),
            QuotesModel("Success doesn’t come to you — you go to it", "Talha Mirza", "Success"),
            QuotesModel("جو ہونے والا ہے وہ ہوکر رہے گا، بس ہمت مت ہارنا۔", "Faiez Rehman", "Life"),
            QuotesModel("جو وقت کے ساتھ نہیں بدلے، وہی اصل انسان ہے۔", "Hamdaan Mirza", "Attitude"),
            QuotesModel("छोटी सोच बड़े सपने नहीं देख सकती।", "Faisal Khan", "Success"),
            QuotesModel("Every love story is beautiful, but ours is my favorite", "Aslam Mirza", "Love"),
            QuotesModel("You are the reason behind my happiness.", "Rehan Ansari", "Love")
        )


        val recyclerView = binding.quotesRecyclerView
//        recyclerView.layoutManager = GridLayoutManager(this@MainActivity, 2)
        recyclerView.layoutManager =
            StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        val adapter = QuotesAdapter(requireContext(), ArrayList(quotesList))
        recyclerView.adapter = adapter

        val all = binding.allBtn
        val love = binding.loveBtn
        val success = binding.successBtn
        val life = binding.lifeBtn
        val friendship = binding.friendshipBtn
        val attitude = binding.attitudeBtn
        val textWhite = ContextCompat.getColor(requireContext(), R.color.white)
        val textBlack = ContextCompat.getColor(requireContext(), R.color.black)

        fun resetButtonBackground() {
            val allButtons = listOf(all, love, success, life, friendship, attitude)
            for (btn in allButtons) {
                btn.setBackgroundResource(R.drawable.shape_white_bg)
                btn.setTextColor(textBlack)
            }
        }

        fun filterQuotes(category: String?, selectedButton: View) {
            resetButtonBackground()

            if (selectedButton is android.widget.Button) {
                selectedButton.setBackgroundResource(R.drawable.shape_black_bg)
                selectedButton.setTextColor(textWhite)
            }

            val result = if (category.isNullOrEmpty()) {
                quotesList
            } else {
                quotesList.filter {
                    it.category.equals(category, ignoreCase = true)
                }
            }
            adapter.updateData(ArrayList(result))
        }

        all.setOnClickListener { filterQuotes(null, all) }
        love.setOnClickListener { filterQuotes("Love", love) }
        success.setOnClickListener { filterQuotes("Success", success) }
        life.setOnClickListener { filterQuotes("Life", life) }
        friendship.setOnClickListener { filterQuotes("Friendship", friendship) }
        attitude.setOnClickListener { filterQuotes("Attitude", attitude) }

        all.performClick()

        return binding.root
    }

}